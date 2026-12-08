package ua.dmamaikin.university.controller;

import java.util.List;

/**
 * Опис (план) підрозділу, який треба створити: назва та плани його складових.
 * Якщо складових не задано, створювач додасть кількість елементів за замовчуванням.
 */
public record UnitPlan(String name, List<UnitPlan> parts) {

    public UnitPlan {
        parts = List.copyOf(parts);
    }

    public static UnitPlan of(String name, UnitPlan... parts) {
        return new UnitPlan(name, List.of(parts));
    }

    public boolean hasParts() {
        return !parts.isEmpty();
    }
}
