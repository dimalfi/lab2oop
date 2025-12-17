package com.example.knife.parser;

import com.example.knife.model.*;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StaxKnifeParser implements KnifeParser {

    @Override
    public Knife parse(Path xmlPath) throws Exception {
        XMLInputFactory factory = XMLInputFactory.newFactory();

        List<Weapon> weapons = new ArrayList<>();

        try (InputStream is = Files.newInputStream(xmlPath)) {
            XMLStreamReader r = factory.createXMLStreamReader(is);

            String currentText = null;

            String id=null, type=null, handy=null, origin=null, value=null;
            List<Visual> visuals = null;

            String lengthCm=null, widthMm=null, bladeMaterial=null, fuller=null;
            String handleMaterial=null, woodType=null;

            String context = null; // "blade" or "handle" for material tag

            while (r.hasNext()) {
                int evt = r.next();

                if (evt == XMLStreamConstants.START_ELEMENT) {
                    String name = r.getLocalName();
                    currentText = "";

                    switch (name) {
                        case "weapon" -> {
                            id = r.getAttributeValue(null, "id");
                            type = handy = origin = value = null;
                            visuals = new ArrayList<>();
                        }
                        case "visual" -> {
                            lengthCm = widthMm = bladeMaterial = fuller = null;
                            handleMaterial = woodType = null;
                        }
                        case "blade", "handle" -> context = name;
                    }

                } else if (evt == XMLStreamConstants.CHARACTERS) {
                    if (!r.isWhiteSpace()) {
                        currentText = (currentText == null ? "" : currentText) + r.getText();
                    }
                } else if (evt == XMLStreamConstants.END_ELEMENT) {
                    String name = r.getLocalName();
                    String text = (currentText == null) ? "" : currentText.trim();

                    switch (name) {
                        case "type" -> type = text;
                        case "handy" -> handy = text;
                        case "origin" -> origin = text;
                        case "value" -> value = text;

                        case "lengthCm" -> lengthCm = text;
                        case "widthMm" -> widthMm = text;

                        case "material" -> {
                            if ("blade".equals(context)) bladeMaterial = text;
                            else if ("handle".equals(context)) handleMaterial = text;
                        }
                        case "fuller" -> fuller = text;
                        case "woodType" -> woodType = text;

                        case "blade", "handle" -> context = null;

                        case "visual" -> {
                            Blade b = ModelBuilders.buildBlade(lengthCm, widthMm, bladeMaterial, fuller);
                            Handle h = ModelBuilders.buildHandle(handleMaterial, woodType);
                            visuals.add(ModelBuilders.buildVisual(b, h));
                        }
                        case "weapon" -> weapons.add(ModelBuilders.buildWeapon(id, type, handy, origin, visuals, value));
                    }

                    currentText = null;
                }
            }
        }

        return new Knife(weapons);
    }
}
