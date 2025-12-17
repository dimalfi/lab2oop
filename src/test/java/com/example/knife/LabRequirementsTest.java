package com.example.knife;

import com.example.knife.model.Knife;
import com.example.knife.parser.DomKnifeParser;
import com.example.knife.parser.KnifeParser;
import com.example.knife.parser.SaxKnifeParser;
import com.example.knife.parser.StaxKnifeParser;
import com.example.knife.util.XmlTransformer;
import com.example.knife.util.XmlValidator;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class LabRequirementsTest {

    private static final Path XML = Path.of("src/main/resources/xml/knife.xml");
    private static final Path XSD = Path.of("src/main/resources/xml/knife.xsd");
    private static final Path XSLT = Path.of("src/main/resources/xslt/group-by-type.xslt");

    @Test
    void xmlValidatesAgainstXsd() throws Exception {
        assertDoesNotThrow(() -> XmlValidator.validate(XML, XSD));
    }

    @Test
    void domSaxStaxProduceSameWeaponCount() throws Exception {
        Knife dom = new DomKnifeParser().parse(XML);
        Knife sax = new SaxKnifeParser().parse(XML);
        Knife stax = new StaxKnifeParser().parse(XML);

        assertEquals(dom.weapons().size(), sax.weapons().size());
        assertEquals(dom.weapons().size(), stax.weapons().size());

        // spot-check ids set
        assertTrue(dom.weapons().stream().allMatch(w -> w.id() != null && !w.id().isBlank()));
        assertTrue(sax.weapons().stream().allMatch(w -> w.id() != null && !w.id().isBlank()));
        assertTrue(stax.weapons().stream().allMatch(w -> w.id() != null && !w.id().isBlank()));
    }

    @Test
    void xsltGroupingCreatesTypeElements() throws Exception {
        Path out = Path.of("target/test-grouped.xml");
        XmlTransformer.transform(XML, XSLT, out);
        assertTrue(Files.exists(out));
        String text = Files.readString(out);

        // We expect element names for types in sample input: ніж, кинджал, шабля
        assertTrue(text.contains("<ніж>"));
        assertTrue(text.contains("<кинджал>"));
        assertTrue(text.contains("<шабля>"));
    }

    @Test
    void businessRuleWoodTypeRequiredForWoodHandle() throws Exception {
        // DOM parse should throw if wood handle doesn't have woodType.
        // We'll create a tiny temp xml with missing woodType.
        String bad = """
<?xml version=\"1.0\" encoding=\"UTF-8\"?>
<Knife xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:noNamespaceSchemaLocation=\"knife.xsd\">
  <weapon id=\"w99\">
    <type>ніж</type>
    <handy>одноручна</handy>
    <origin>Україна</origin>
    <visual>
      <blade><lengthCm>10</lengthCm><widthMm>10</widthMm><material>сталь</material><fuller>false</fuller></blade>
      <handle><material>дерево</material></handle>
    </visual>
    <value>false</value>
  </weapon>
</Knife>
""";

        Path tmp = Path.of("target/bad.xml");
        Files.createDirectories(tmp.getParent());
        Files.writeString(tmp, bad);

        // XSD allows woodType optional; rule is checked in code
        KnifeParser dom = new DomKnifeParser();
        assertThrows(IllegalArgumentException.class, () -> dom.parse(tmp));
    }
}
