package org.fpml.xml;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * The FpML 5.13 Confirmation XSDs shipped in the jar, compiled once (a {@link Schema} is thread-safe).
 */
final class FpmlSchema {

    private FpmlSchema() {
    }

    private static final class Holder {
        static final Schema SCHEMA = load();
    }

    private static Schema load() {
        URL url = FpmlSchema.class.getResource(Fpml.SCHEMA_RESOURCE);
        if (url == null) {
            throw new FpmlXmlException("FpML schema not found on the classpath: " + Fpml.SCHEMA_RESOURCE);
        }
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            // the schemas import each other from the jar (or the file system when running from IDE)
            factory.setProperty(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "file,jar,jrt");
            factory.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            return factory.newSchema(url);
        } catch (SAXException e) {
            throw new FpmlXmlException("Cannot load FpML schema: " + e.getMessage(), e);
        }
    }

    /** Validates the source and throws with every error found. */
    static void validate(Source source) {
        Validator validator = Holder.SCHEMA.newValidator();
        List<String> errors = new ArrayList<>();
        try {
            validator.setProperty(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
            validator.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            validator.setErrorHandler(new ErrorHandler() {
                @Override
                public void warning(SAXParseException e) {
                    // ignored
                }

                @Override
                public void error(SAXParseException e) {
                    errors.add(describe(e));
                }

                @Override
                public void fatalError(SAXParseException e) {
                    errors.add(describe(e));
                }
            });
            validator.validate(source);
        } catch (SAXException e) {
            if (errors.isEmpty()) {
                errors.add(e.getMessage());
            }
        } catch (IOException e) {
            throw new FpmlXmlException("Cannot read FpML document: " + e.getMessage(), e);
        }
        if (!errors.isEmpty()) {
            throw new FpmlXmlException("FpML document is not valid against the 5.13 confirmation schema:\n - "
                    + String.join("\n - ", errors));
        }
    }

    private static String describe(SAXParseException e) {
        return e.getLineNumber() > 0 ? "line " + e.getLineNumber() + ": " + e.getMessage() : e.getMessage();
    }
}
