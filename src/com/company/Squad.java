package com.company;

import java.util.ArrayList;
import java.util.List;

/** Отряд из боевых единиц любых типов. */
public class Squad {
    private final List<Unit> units = new ArrayList<>();

    public void addUnit(Unit unit) {
        units.add(unit);
    }

    public int totalStrength() {
        int total = 0;
        for (Unit unit : units) {
            total += unit.getAttack();
        }
        return total;
    }
}
