package com.example.knife.parser;

import com.example.knife.model.*;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DomKnifeParser implements KnifeParser {

    @Override
    public Knife parse(Path xmlPath) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(false);

        Document doc = dbf.newDocumentBuilder().parse(xmlPath.toFile());
        doc.getDocumentElement().normalize();

        NodeList weaponNodes = doc.getElementsByTagName("weapon");
        List<Weapon> weapons = new ArrayList<>();

        for (int i = 0; i < weaponNodes.getLength(); i++) {
            Element wEl = (Element) weaponNodes.item(i);
            weapons.add(parseWeapon(wEl));
        }

        return new Knife(weapons);
    }

    private Weapon parseWeapon(Element wEl) {
        String id = wEl.getAttribute("id");
        String type = text(wEl, "type");
        String handy = text(wEl, "handy");
        String origin = text(wEl, "origin");
        String value = text(wEl, "value");

        NodeList visualNodes = wEl.getElementsByTagName("visual");
        List<Visual> visuals = new ArrayList<>();
        for (int j = 0; j < visualNodes.getLength(); j++) {
            Element vEl = (Element) visualNodes.item(j);
            visuals.add(parseVisual(vEl));
        }

        return ModelBuilders.buildWeapon(id, type, handy, origin, visuals, value);
    }

    private Visual parseVisual(Element vEl) {
        Element bladeEl = (Element) vEl.getElementsByTagName("blade").item(0);
        Element handleEl = (Element) vEl.getElementsByTagName("handle").item(0);

        Blade blade = ModelBuilders.buildBlade(
                text(bladeEl, "lengthCm"),
                text(bladeEl, "widthMm"),
                text(bladeEl, "material"),
                text(bladeEl, "fuller")
        );

        String handleMaterial = text(handleEl, "material");
        String woodType = optText(handleEl, "woodType");

        Handle handle = ModelBuilders.buildHandle(handleMaterial, woodType);
        return ModelBuilders.buildVisual(blade, handle);
    }

    private static String text(Element parent, String tag) {
        NodeList nl = parent.getElementsByTagName(tag);
        if (nl.getLength() == 0) throw new IllegalArgumentException("Missing tag: " + tag);
        return nl.item(0).getTextContent().trim();
    }

    private static String optText(Element parent, String tag) {
        NodeList nl = parent.getElementsByTagName(tag);
        if (nl.getLength() == 0) return null;
        return nl.item(0).getTextContent().trim();
    }
}
