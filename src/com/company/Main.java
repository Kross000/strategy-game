package com.company;

public class Main {

    public static void main(String[] args) {
        Spearman spearman = new Spearman();
        Archer archer = new Archer();
        Horseman horseman = new Horseman();

        spearman.attack(archer);
        System.out.println("Здоровье лучника после атаки копейщика: " + archer.getHealth());

        archer.piercingShot(spearman);
        System.out.println("Здоровье копейщика после пронзающего выстрела: " + spearman.getHealth());

        // Стратегию можно заменить во время выполнения программы
        horseman.setAttackStrategy(new Charge());
        horseman.attack(spearman);
        System.out.println("Здоровье копейщика после натиска всадника: " + spearman.getHealth());

        Squad squad = new Squad();
        squad.addUnit(spearman);
        squad.addUnit(archer);
        squad.addUnit(horseman);
        System.out.println("Сила отряда: " + squad.totalStrength());
    }
}
