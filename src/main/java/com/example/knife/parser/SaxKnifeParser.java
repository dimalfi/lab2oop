package com.example.knife.parser;

import com.example.knife.model.*;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParserFactory;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class SaxKnifeParser implements KnifeParser {

    @Override
    public Knife parse(Path xmlPath) throws Exception {
        SAXParserFactory spf = SAXParserFactory.newInstance();
        spf.setNamespaceAware(false);

        Handler handler = new Handler();
        spf.newSAXParser().parse(xmlPath.toFile(), handler);
        return new Knife(handler.weapons);
    }

    private static class Handler extends DefaultHandler {
        private final List<Weapon> weapons = new ArrayList<>();
        private final Deque<String> stack = new ArrayDeque<>();
        private final StringBuilder buf = new StringBuilder();

        private String id, type, handy, origin, value;
        private List<Visual> visuals;

        private String lengthCm, widthMm, bladeMaterial, fuller;
        private String handleMaterial, woodType;

        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) {
            stack.push(qName);
            buf.setLength(0);

            switch (qName) {
                case "weapon" -> {
                    id = attributes.getValue("id");
                    type = handy = origin = value = null;
                    visuals = new ArrayList<>();
                }
                case "visual" -> {
                    lengthCm = widthMm = bladeMaterial = fuller = null;
                    handleMaterial = woodType = null;
                }
            }
        }

        @Override
        public void characters(char[] ch, int start, int length) {
            buf.append(ch, start, length);
        }

        @Override
        public void endElement(String uri, String localName, String qName) {
            String text = buf.toString().trim();
            String parent = stack.size() > 1 ? stack.toArray(new String[0])[1] : null;

            switch (qName) {
                case "type" -> type = text;
                case "handy" -> handy = text;
                case "origin" -> origin = text;
                case "value" -> value = text;

                case "lengthCm" -> lengthCm = text;
                case "widthMm" -> widthMm = text;

                case "material" -> {
                    if ("blade".equals(parent)) bladeMaterial = text;
                    else if ("handle".equals(parent)) handleMaterial = text;
                }

                case "fuller" -> fuller = text;
                case "woodType" -> woodType = text;

                case "visual" -> {
                    Blade b = ModelBuilders.buildBlade(lengthCm, widthMm, bladeMaterial, fuller);
                    Handle h = ModelBuilders.buildHandle(handleMaterial, woodType);
                    visuals.add(ModelBuilders.buildVisual(b, h));
                }

                case "weapon" -> weapons.add(ModelBuilders.buildWeapon(id, type, handy, origin, visuals, value));
            }

            stack.pop();
            buf.setLength(0);
        }
    }
}
