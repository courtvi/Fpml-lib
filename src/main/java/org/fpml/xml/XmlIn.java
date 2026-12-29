package org.fpml.xml;

import org.w3c.dom.Element;
import org.w3c.dom.Node;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

/**
 * Read cursor on an FpML element: gives access to the child elements by name and remembers which ones were used,
 * so that the children the model does not know are reported ({@link #done()}).
 */
final class XmlIn {

    /** Shared state of one read. */
    static final class Context {
        private final boolean strict;
        private final List<String> ignored = new ArrayList<>();

        Context(boolean strict) {
            this.strict = strict;
        }

        void unsupported(String path) {
            if (strict) {
                throw new FpmlXmlException("Unsupported element: " + path);
            }
            ignored.add(path);
        }

        List<String> ignored() {
            return ignored;
        }
    }

    private final Element element;
    private final String path;
    private final Context context;
    private final Set<Element> consumed = new HashSet<>();

    XmlIn(Element element, String path, Context context) {
        this.element = element;
        this.path = path;
        this.context = context;
    }

    static XmlIn root(Element element, Context context) {
        return new XmlIn(element, "/" + element.getLocalName(), context);
    }

    String path() {
        return path;
    }

    String name() {
        return element.getLocalName();
    }

    /** All FpML child elements, in document order, marked as used. */
    List<XmlIn> children() {
        List<XmlIn> result = new ArrayList<>();
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element e && Fpml.NAMESPACE.equals(e.getNamespaceURI())) {
                consumed.add(e);
                result.add(new XmlIn(e, path + "/" + e.getLocalName(), context));
            }
        }
        return result;
    }

    List<XmlIn> all(String name) {
        List<XmlIn> result = new ArrayList<>();
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element e && Fpml.NAMESPACE.equals(e.getNamespaceURI()) && name.equals(e.getLocalName())) {
                consumed.add(e);
                result.add(new XmlIn(e, path + "/" + name, context));
            }
        }
        return result;
    }

    Optional<XmlIn> opt(String name) {
        List<XmlIn> found = all(name);
        if (found.size() > 1) {
            throw new FpmlXmlException(path + ": only one <" + name + "> allowed");
        }
        return found.stream().findFirst();
    }

    XmlIn req(String name) {
        return opt(name).orElseThrow(() -> new FpmlXmlException(path + ": missing <" + name + ">"));
    }

    boolean has(String name) {
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element e && Fpml.NAMESPACE.equals(e.getNamespaceURI()) && name.equals(e.getLocalName())) {
                return true;
            }
        }
        return false;
    }

    /** The single child element, whatever its namespace ({@code xsd:any}), marked as used. */
    Element anyChild() {
        Element found = null;
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element e) {
                if (found != null) {
                    throw new FpmlXmlException(path + ": exactly one child element expected");
                }
                found = e;
            }
        }
        if (found == null) {
            throw new FpmlXmlException(path + ": exactly one child element expected");
        }
        consumed.add(found);
        return found;
    }

    /** Text content as written. */
    String text() {
        return element.getTextContent();
    }

    /** Text content without leading/trailing whitespace (dates, numbers, booleans, enums). */
    String trimmed() {
        return element.getTextContent().strip();
    }

    Optional<String> attr(String name) {
        return element.hasAttribute(name) ? Optional.of(element.getAttribute(name)) : Optional.empty();
    }

    String reqAttr(String name) {
        return attr(name).orElseThrow(() -> new FpmlXmlException(path + ": missing attribute @" + name));
    }

    /** Applies the mapping, then reports the unused children. Model errors are given the element path. */
    <T> T as(Function<XmlIn, T> mapping) {
        T value;
        try {
            value = mapping.apply(this);
        } catch (IllegalArgumentException | java.time.DateTimeException e) {
            throw new FpmlXmlException(path + ": " + e.getMessage(), e);
        }
        done();
        return value;
    }

    void done() {
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element e && !consumed.contains(e)) {
                context.unsupported(path + "/" + e.getLocalName());
            }
        }
    }
}
