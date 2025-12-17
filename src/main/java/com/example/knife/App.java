package com.example.knife;

import com.example.knife.model.Knife;
import com.example.knife.parser.DomKnifeParser;
import com.example.knife.parser.KnifeParser;
import com.example.knife.parser.SaxKnifeParser;
import com.example.knife.parser.StaxKnifeParser;
import com.example.knife.util.KnifeSorter;
import com.example.knife.util.XmlTransformer;
import com.example.knife.util.XmlValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) throws Exception {
        String mode = (args.length > 0) ? args[0].trim().toUpperCase() : "DOM";

        Path xml = Path.of("src/main/resources/xml/knife.xml");
        Path xsd = Path.of("src/main/resources/xml/knife.xsd");
        Path xslt = Path.of("src/main/resources/xslt/group-by-type.xslt");
        Path out = Path.of("target/grouped.xml");

        // 4) Validate
        log.info("Validating XML against XSD...");
        XmlValidator.validate(xml, xsd);
        log.info("Validation OK");

        // 3) Parse with selected parser
        KnifeParser parser = switch (mode) {
            case "SAX" -> new SaxKnifeParser();
            case "STAX" -> new StaxKnifeParser();
            default -> new DomKnifeParser();
        };

        log.info("Parsing using {}...", mode);
        Knife knife = parser.parse(xml);

        // Comparator sorting (example: weapons by origin then type, visuals by blade length)
        KnifeSorter.sortInPlace(knife);

        log.info("Parsed weapons: {}", knife.weapons().size());
        knife.weapons().forEach(w ->
                log.info("Weapon {}: type={}, origin={}, visuals={}",
                        w.id(), w.type(), w.origin(), w.visuals().size()));

        // 5) XSLT transform
        log.info("Applying XSLT grouping by type -> {}", out.toAbsolutePath());
        XmlTransformer.transform(xml, xslt, out);
        log.info("Done.");
    }
}
