package com.example.knife.model;

public enum BladeMaterial {
    СТАЛЬ("сталь"),
    ЧАВУН("чавун"),
    МІДЬ("мідь"),
    ТИТАН("титан");

    private final String xml;
    BladeMaterial(String xml) { this.xml = xml; }
    public String xml() { return xml; }
    public static BladeMaterial fromXml(String s) {
        for (BladeMaterial m : values()) if (m.xml.equalsIgnoreCase(s)) return m;
        throw new IllegalArgumentException("Unknown BladeMaterial: " + s);
    }
}
