package org.fpml.doc;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import java.io.ByteArrayInputStream;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;

/**
 * FpML complexType {@code UnprocessedElementWrapper} (fpml-doc): wraps any one XML element, not validated
 * ({@code processContents="skip"}). Used by {@code originalMessage} to return the message being answered.
 * <p>
 * The element is kept as XML text in a normalized form: well-formedness is checked (no DOCTYPE allowed),
 * whitespace-only text nodes (indentation) are removed and there is no XML declaration. So the same element
 * gives the same text whatever its indentation, and survives any number of write / read passes.
 */
public final class UnprocessedElementWrapper {

    private String xml;

    /** @param xml one XML element, e.g. {@code <executionNotification xmlns="...">...</executionNotification>} */
    public UnprocessedElementWrapper(String xml) {
        if (xml == null || xml.isBlank()) {
            throw new IllegalArgumentException("UnprocessedElementWrapper xml must not be empty");
        }
        this.xml = normalize(xml.strip());
    }

    public String getXml() {
        return xml;
    }

    private static String normalize(String xml) {
        Document doc;
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setExpandEntityReferences(false);
            DocumentBuilder builder = factory.newDocumentBuilder();
            builder.setErrorHandler(null);
            doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new IllegalArgumentException("UnprocessedElementWrapper expects one well-formed XML element: " + e.getMessage(), e);
        }
        removeIndentation(doc.getDocumentElement());
        try {
            TransformerFactory factory = TransformerFactory.newInstance();
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            Transformer transformer = factory.newTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            StringWriter out = new StringWriter();
            transformer.transform(new DOMSource(doc.getDocumentElement()), new StreamResult(out));
            return out.toString();
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot serialize the wrapped element: " + e.getMessage(), e);
        }
    }

    private static void removeIndentation(Element element) {
        boolean hasElementChild = false;
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element) {
                hasElementChild = true;
                break;
            }
        }
        Node n = element.getFirstChild();
        while (n != null) {
            Node next = n.getNextSibling();
            if (n instanceof Element child) {
                removeIndentation(child);
            } else if (hasElementChild && n.getNodeType() == Node.TEXT_NODE && n.getNodeValue().isBlank()) {
                element.removeChild(n);
            }
            n = next;
        }
    }

    public void setXml(String v) {
        this.xml = new UnprocessedElementWrapper(v).xml;
    }

}
