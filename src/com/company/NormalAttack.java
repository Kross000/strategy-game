package com.company;

/** Обычная атака: броня цели уменьшает урон, но урон не бывает отрицательным. */
public class NormalAttack implements AttackStrategy {
    @Override
    public int calculateDamage(int attack, int armour) {
        return Math.max(0, attack - armour);
    }
}
