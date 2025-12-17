package com.example.knife.parser;

import com.example.knife.model.*;

import java.util.ArrayList;
import java.util.List;

final class ModelBuilders {
    private ModelBuilders() {}

    static Weapon buildWeapon(String id, String type, String handy, String origin,
                              List<Visual> visuals, String value) {
        // business rule check for handle woodType when material==дерево is done per-visual in buildHandle
        return new Weapon(
                id,
                WeaponType.fromXml(type),
                Handy.fromXml(handy),
                origin,
                visuals,
                Boolean.parseBoolean(value)
        );
    }

    static Blade buildBlade(String lengthCm, String widthMm, String material, String fuller) {
        return new Blade(
                Integer.parseInt(lengthCm),
                Integer.parseInt(widthMm),
                BladeMaterial.fromXml(material),
                Boolean.parseBoolean(fuller)
        );
    }

    static Handle buildHandle(String material, String woodType) {
        HandleMaterial hm = HandleMaterial.fromXml(material);
        if (hm == HandleMaterial.ДЕРЕВО && (woodType == null || woodType.isBlank())) {
            throw new IllegalArgumentException("Handle material is 'дерево' but woodType is missing");
        }
        if (hm != HandleMaterial.ДЕРЕВО) {
            woodType = null; // normalize
        }
        return new Handle(hm, woodType);
    }

    static Visual buildVisual(Blade blade, Handle handle) {
        return new Visual(blade, handle);
    }
}
