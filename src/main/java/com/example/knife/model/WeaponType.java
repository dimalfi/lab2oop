package com.example.knife.model;

public enum WeaponType {
    НІЖ("ніж"),
    КИНДЖАЛ("кинджал"),
    ШАБЛЯ("шабля"),
    МЕЧ("меч"),
    СОКИРА("сокира");

    private final String xml;
    WeaponType(String xml) { this.xml = xml; }
    public String xml() { return xml; }

    public static WeaponType fromXml(String s) {
        for (WeaponType t : values()) if (t.xml.equalsIgnoreCase(s)) return t;
        throw new IllegalArgumentException("Unknown WeaponType: " + s);
    }
}
