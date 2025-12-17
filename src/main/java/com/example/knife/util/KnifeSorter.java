package com.example.knife.util;

import com.example.knife.model.Knife;
import com.example.knife.model.Visual;
import com.example.knife.model.Weapon;

import java.util.Comparator;

public final class KnifeSorter {
    private KnifeSorter() {}

    public static void sortInPlace(Knife knife) {
        // Sort weapons by origin, then type, then id
        knife.weapons().sort(Comparator
                .comparing(Weapon::origin, Comparator.nullsLast(String::compareToIgnoreCase))
                .thenComparing(w -> w.type().name())
                .thenComparing(Weapon::id));

        // Sort visuals inside each weapon by blade length (ascending), then width
        for (Weapon w : knife.weapons()) {
            w.visuals().sort(Comparator
                    .comparing((Visual v) -> v.blade().lengthCm())
                    .thenComparing(v -> v.blade().widthMm()));
        }
    }
}
