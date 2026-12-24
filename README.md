# Strategy

Учебный проект по МДК 2.2 «Инструментальные средства разработки»: рефакторинг игровой модели боя с помощью паттерна «Стратегия».

## Запуск (JDK 17+)

    javac -encoding UTF-8 -d out src/com/company/*.java
    java -cp out com.company.Main

Или откройте папку в IntelliJ IDEA и запустите `Main`.

## Структура

- `Unit` — общий класс боевой единицы: `Archer`, `Spearman`, `Horseman`
- `AttackStrategy` — интерфейс стратегии: `NormalAttack`, `PiercingShot`, `Charge`
- `Squad` — отряд
