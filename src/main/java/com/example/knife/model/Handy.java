package com.example.knife.model;

public enum Handy {
    ОДНОРУЧНА("одноручна"),
    ДВОРУЧНА("дворучна");

    private final String xml;
    Handy(String xml) { this.xml = xml; }
    public String xml() { return xml; }

    public static Handy fromXml(String s) {
        for (Handy h : values()) if (h.xml.equalsIgnoreCase(s)) return h;
        throw new IllegalArgumentException("Unknown Handy: " + s);
    }
}
