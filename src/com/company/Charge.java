package com.company;

/** Натиск: двойной урон без учёта брони. */
public class Charge implements AttackStrategy {
    @Override
    public int calculateDamage(int attack, int armour) {
        return attack * 2;
    }
}
