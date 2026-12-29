package org.fpml.json;

import org.fpml.xml.Fpml;
import org.fpml.xml.FpmlXmlException;
import org.fpml.xml.XmlText;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Converts an FpML DOM tree to JSON and back. Conventions:
 * <ul>
 *   <li>an element becomes a key, in document (XSD) order;</li>
 *   <li>an element that can repeat ({@code party}, {@code partyTradeIdentifier}, {@code tradeId}...) is always an array;</li>
 *   <li>attributes ({@code id}, {@code href}, {@code fpmlVersion}, {@code expectedBuild}, {@code actualBuild}, {@code locationType},
 *   {@code ...Scheme}) are keys of the element's object;</li>
 *   <li>text with no attribute is a plain value ({@code "currency": "EUR"}); text with attributes is under
 *   {@code "value"} ({@code "tradeId": {"value": "ABN1234", "tradeIdScheme": "..."}}); an empty element is {@code {}};</li>
 *   <li>xsd:boolean elements are JSON booleans, integer elements are JSON numbers, decimals stay strings
 *   (no precision loss in JavaScript clients; numbers are accepted on input);</li>
 *   <li>{@code originalMessage} (xsd:any) is a string containing the XML of the original message;</li>
 *   <li>{@code events} / {@code fallbacks} (substitution groups) are arrays of one-key objects,
 *   e.g. {@code [{"priceSourceDisruption": {}}, {"valuationPostponement": {"maximumNumberOfDays": 14}}]}.</li>
 * </ul>
 */
final class JsonDom {

    static final String VALUE = "value";

    private static final Set<String> ARRAYS = Set.of(
            "executionNotification/validation", "executionNotification/party", "executionNotification/account",
            "executionRetracted/validation", "executionRetracted/party", "executionRetracted/account",
            "executionException/validation", "executionException/reason", "reason/additionalData",
            "executionAcknowledgement/validation", "executionAcknowledgement/party", "executionAcknowledgement/account",
            "tradeReferenceInformation/partyTradeIdentifier", "tradeReferenceInformation/partyTradeInformation",
            "header/sendTo", "header/copyTo",
            "onBehalfOf/accountReference",
            "trade/otherPartyPayment", "trade/brokerPartyReference", "trade/determiningParty", "trade/hedgingParty",
            "tradeHeader/partyTradeIdentifier", "tradeHeader/partyTradeInformation",
            "partyTradeIdentifier/tradeId", "partyTradeIdentifier/linkId",
            "party/partyId", "account/accountId",
            "fxSingleLeg/secondaryAssetClass", "fxSingleLeg/productType", "fxSingleLeg/productId",
            "fxSingleLeg/assetClass", "fxSingleLeg/disruption",
            "exchangeRate/crossRate",
            "businessCenters/businessCenter",
            "settlementInstruction/intermediaryInformation", "settlementInstruction/splitSettlement",
            "routingIds/routingId",
            "routingIdsAndExplicitDetails/routingIds", "routingIdsAndExplicitDetails/routingReferenceText",
            "routingExplicitDetails/routingReferenceText",
            "streetAddress/streetLine",
            "nonDeliverableSettlement/fixing", "nonDeliverableSettlement/rateSourceFixing",
            "disruption/provisions",
            "priceMateriality/secondaryRateSource", "fallbackReferencePrice/secondaryRateSource");

    private static final Set<String> SUBSTITUTION_CONTAINERS = Set.of("events", "fallbacks");

    /** Elements of type UnprocessedElementWrapper (xsd:any): their content stays XML, as a JSON string. */
    private static final Set<String> XML_WRAPPERS = Set.of("originalMessage");

    private static final Set<String> BOOLEANS = Set.of(
            "isCorrection", "isAccountingHedge", "intentToClear", "nonStandardTerms", "offMarketPrice",
            "compressedTrade", "isDisputed");

    private static final Set<String> INTEGERS = Set.of(
            "sequenceNumber", "periodMultiplier", "intermediarySequenceNumber", "maximumNumberOfDays",
            "expectedBuild", "actualBuild");

    private static final Set<String> ATTRIBUTES = Set.of("id", "href", "fpmlVersion", "expectedBuild", "actualBuild", "locationType");

    private JsonDom() {
    }

    static boolean isAttribute(String key) {
        return ATTRIBUTES.contains(key) || key.endsWith("Scheme");
    }

    // ---------------------------------------------------------------- DOM -> JSON

    static Map<String, Object> toJson(Element root) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put(root.getLocalName(), element(root));
        return json;
    }

    private static Object element(Element e) {
        String name = e.getLocalName();
        List<Element> children = children(e);
        if (XML_WRAPPERS.contains(name) && children.size() == 1) {
            return XmlText.serialize(children.get(0));
        }
        if (SUBSTITUTION_CONTAINERS.contains(name)) {
            List<Object> list = new ArrayList<>();
            for (Element c : children) {
                Map<String, Object> one = new LinkedHashMap<>();
                one.put(c.getLocalName(), element(c));
                list.add(one);
            }
            return list;
        }
        Map<String, Object> attributes = attributes(e);
        if (children.isEmpty()) {
            String text = e.getTextContent();
            if (attributes.isEmpty()) {
                return text.isEmpty() ? new LinkedHashMap<>() : scalar(name, text);
            }
            if (text.isEmpty()) {
                return attributes;
            }
            Map<String, Object> object = new LinkedHashMap<>();
            object.put(VALUE, scalar(name, text));
            object.putAll(attributes);
            return object;
        }
        Map<String, Object> object = attributes;
        for (Element c : children) {
            String key = c.getLocalName();
            Object value = element(c);
            if (ARRAYS.contains(name + "/" + key)) {
                @SuppressWarnings("unchecked")
                List<Object> list = (List<Object>) object.computeIfAbsent(key, k -> new ArrayList<>());
                list.add(value);
            } else if (object.containsKey(key)) {
                throw new FpmlJsonException("Repeated element <" + key + "> in <" + name + "> has no JSON mapping");
            } else {
                object.put(key, value);
            }
        }
        return object;
    }

    private static Map<String, Object> attributes(Element e) {
        Map<String, Object> map = new LinkedHashMap<>();
        NamedNodeMap attributes = e.getAttributes();
        for (int i = 0; i < attributes.getLength(); i++) {
            Attr a = (Attr) attributes.item(i);
            if ("http://www.w3.org/2000/xmlns/".equals(a.getNamespaceURI()) || a.getName().startsWith("xmlns")) {
                continue;
            }
            map.put(a.getLocalName() != null ? a.getLocalName() : a.getName(), scalar(a.getName(), a.getValue()));
        }
        return map;
    }

    private static Object scalar(String name, String text) {
        if (BOOLEANS.contains(name)) {
            return switch (text.strip()) {
                case "true", "1" -> Boolean.TRUE;
                case "false", "0" -> Boolean.FALSE;
                default -> text;
            };
        }
        if (INTEGERS.contains(name)) {
            try {
                return new BigDecimal(text.strip());
            } catch (NumberFormatException e) {
                return text;
            }
        }
        return text;
    }

    private static List<Element> children(Element e) {
        List<Element> list = new ArrayList<>();
        for (Node n = e.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element c) {
                list.add(c);
            }
        }
        return list;
    }

    // ---------------------------------------------------------------- JSON -> DOM

    static Document toDom(Object json) {
        if (!(json instanceof Map<?, ?> root) || root.size() != 1) {
            throw new FpmlJsonException("A JSON object with a single key, the message name, is expected");
        }
        Map.Entry<?, ?> entry = root.entrySet().iterator().next();
        Document doc = newDocument();
        String name = (String) entry.getKey();
        Element element = doc.createElementNS(Fpml.NAMESPACE, name);
        doc.appendChild(element);
        fill(doc, element, entry.getValue(), "/" + name);
        return doc;
    }

    private static void fill(Document doc, Element element, Object value, String path) {
        String name = element.getLocalName();
        if (XML_WRAPPERS.contains(name)) {
            if (!(value instanceof String xml)) {
                throw new FpmlJsonException(path + ": a string containing one XML element is expected");
            }
            try {
                element.appendChild(doc.importNode(XmlText.parseElement(xml), true));
            } catch (FpmlXmlException e) {
                throw new FpmlJsonException(path + ": " + e.getMessage(), e);
            }
            return;
        }
        if (value instanceof Map<?, ?> map) {
            for (Map.Entry<?, ?> e : map.entrySet()) {
                String key = (String) e.getKey();
                Object v = e.getValue();
                if (v == null) {
                    continue;
                }
                if (VALUE.equals(key)) {
                    element.appendChild(doc.createTextNode(text(v, path + "/" + VALUE)));
                } else if (isAttribute(key)) {
                    element.setAttribute(key, text(v, path + "/" + key));
                } else if (v instanceof List<?> list && !SUBSTITUTION_CONTAINERS.contains(key)) {
                    for (Object item : list) {
                        child(doc, element, key, item, path + "/" + key);
                    }
                } else {
                    child(doc, element, key, v, path + "/" + key);
                }
            }
        } else if (value instanceof List<?> list && SUBSTITUTION_CONTAINERS.contains(name)) {
            for (Object item : list) {
                if (!(item instanceof Map<?, ?> one) || one.size() != 1) {
                    throw new FpmlJsonException(path + ": each item must be an object with a single key, the element name");
                }
                Map.Entry<?, ?> e = one.entrySet().iterator().next();
                child(doc, element, (String) e.getKey(), e.getValue(), path + "/" + e.getKey());
            }
        } else if (value instanceof List<?>) {
            throw new FpmlJsonException(path + ": an array is not allowed here");
        } else if (value != null) {
            element.appendChild(doc.createTextNode(text(value, path)));
        }
    }

    private static void child(Document doc, Element parent, String name, Object value, String path) {
        if (value == null) {
            return;
        }
        Element child = doc.createElementNS(Fpml.NAMESPACE, name);
        parent.appendChild(child);
        fill(doc, child, value, path);
    }

    private static String text(Object value, String path) {
        if (value instanceof String s) {
            return s;
        }
        if (value instanceof BigDecimal d) {
            return d.toPlainString();
        }
        if (value instanceof Boolean b) {
            return b.toString();
        }
        throw new FpmlJsonException(path + ": a string, number or boolean is expected");
    }

    private static Document newDocument() {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            return factory.newDocumentBuilder().newDocument();
        } catch (ParserConfigurationException e) {
            throw new FpmlJsonException("Cannot create DOM document: " + e.getMessage(), e);
        }
    }
}
