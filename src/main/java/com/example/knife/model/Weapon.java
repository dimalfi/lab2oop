package com.example.knife.model;

import java.util.ArrayList;
import java.util.List;

public record Weapon(
        String id,
        WeaponType type,
        Handy handy,
        String origin,
        List<Visual> visuals,
        boolean value
) {
    public Weapon {
        visuals = (visuals == null) ? new ArrayList<>() : new ArrayList<>(visuals);
    }
    public List<Visual> visuals() { return visuals; }
}
