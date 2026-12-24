package com.company;

import java.util.Objects;

/** Базовый класс боевой единицы: общие характеристики и поведение. */
public abstract class Unit {
    private int health;
    private int attack;
    private int armour;
    private AttackStrategy attackStrategy = new NormalAttack();

    protected Unit(int health, int attack, int armour) {
        this.health = health;
        this.attack = attack;
        this.armour = armour;
    }

    /** Атака с текущей стратегией. */
    public void attack(Unit enemy) {
        attack(enemy, attackStrategy);
    }

    /** Разовый удар с указанной стратегией. */
    protected void attack(Unit enemy, AttackStrategy strategy) {
        enemy.takeDamage(strategy.calculateDamage(attack, enemy.armour));
    }

    private void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = Objects.requireNonNull(attackStrategy);
    }

    public int getHealth() { return health; }
    public int getAttack() { return attack; }
    public int getArmour() { return armour; }

    public void setHealth(int health) { this.health = health; }
    public void setAttack(int attack) { this.attack = attack; }
    public void setArmour(int armour) { this.armour = armour; }
}
