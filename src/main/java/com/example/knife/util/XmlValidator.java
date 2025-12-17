package com.example.knife.util;

import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import java.io.IOException;
import java.nio.file.Path;

public final class XmlValidator {
    private XmlValidator() {}

    public static void validate(Path xml, Path xsd) throws SAXException, IOException {
        SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        var schema = factory.newSchema(xsd.toFile());
        var validator = schema.newValidator();
        validator.validate(new StreamSource(xml.toFile()));
    }
}
