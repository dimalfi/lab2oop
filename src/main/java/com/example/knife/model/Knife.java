package com.example.knife.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Domain model used by SAX/DOM/StAX parsers.
 * (Additionally, JAXB classes are generated from XSD into com.example.knife.generated)
 */
public record Knife(List<Weapon> weapons) {
    public Knife {
        weapons = (weapons == null) ? new ArrayList<>() : new ArrayList<>(weapons);
    }
    public List<Weapon> weapons() { return weapons; }
}
