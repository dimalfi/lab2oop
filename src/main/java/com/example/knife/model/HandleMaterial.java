package com.example.knife.model;

public enum HandleMaterial {
    ДЕРЕВО("дерево"),
    ПЛАСТИК("пластик"),
    МЕТАЛ("метал");

    private final String xml;
    HandleMaterial(String xml) { this.xml = xml; }
    public String xml() { return xml; }
    public static HandleMaterial fromXml(String s) {
        for (HandleMaterial m : values()) if (m.xml.equalsIgnoreCase(s)) return m;
        throw new IllegalArgumentException("Unknown HandleMaterial: " + s);
    }
}
