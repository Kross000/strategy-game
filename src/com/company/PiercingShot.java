package com.company;

/** Пронзающий выстрел: игнорирует броню. */
public class PiercingShot implements AttackStrategy {
    @Override
    public int calculateDamage(int attack, int armour) {
        return attack;
    }
}
