package com.example.knife.util;

import javax.xml.transform.Source;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.nio.file.Files;
import java.nio.file.Path;

public final class XmlTransformer {
    private XmlTransformer() {}

    public static void transform(Path xml, Path xslt, Path output) throws Exception {
        Files.createDirectories(output.getParent());

        TransformerFactory tf = TransformerFactory.newInstance();
        var t = tf.newTransformer(new StreamSource(xslt.toFile()));
        Source src = new StreamSource(xml.toFile());
        t.transform(src, new StreamResult(output.toFile()));
    }
}
