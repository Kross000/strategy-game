package com.company;

/** Стратегия атаки: определяет, какой урон наносит удар. */
public interface AttackStrategy {
    int calculateDamage(int attack, int armour);
}
