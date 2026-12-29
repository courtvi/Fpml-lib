package org.fpml.enums;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class XsdEnumerations {

    private static final String XSD = "/xsd/fpml-5-13/confirmation/fpml-enum-5-13.xsd";
    private static final String XSD_NS = XMLConstants.W3C_XML_SCHEMA_NS_URI;

    private XsdEnumerations() {
    }

    static List<String> values(String simpleTypeName) {
        try (InputStream in = XsdEnumerations.class.getResourceAsStream(XSD)) {
            if (in == null) {
                throw new IllegalStateException("not found on the classpath: " + XSD);
            }
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            NodeList types = factory.newDocumentBuilder().parse(in).getElementsByTagNameNS(XSD_NS, "simpleType");
            for (int i = 0; i < types.getLength(); i++) {
                Element type = (Element) types.item(i);
                if (simpleTypeName.equals(type.getAttribute("name"))) {
                    List<String> values = new ArrayList<>();
                    NodeList enumerations = type.getElementsByTagNameNS(XSD_NS, "enumeration");
                    for (int j = 0; j < enumerations.getLength(); j++) {
                        values.add(((Element) enumerations.item(j)).getAttribute("value"));
                    }
                    return values;
                }
            }
            throw new IllegalStateException("simpleType not found: " + simpleTypeName);
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    static List<String> comparable(List<String> names) {
        return names.stream().map(n -> n.replace("_", "").toUpperCase(Locale.ROOT)).toList();
    }

    static List<String> constants(Class<? extends Enum<?>> type) {
        List<String> names = new ArrayList<>();
        for (Enum<?> constant : type.getEnumConstants()) {
            names.add(constant.name());
        }
        return names;
    }
}
