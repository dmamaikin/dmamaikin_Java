package ua.dmamaikin.university.controller;

import ua.dmamaikin.university.model.Human;
import ua.dmamaikin.university.model.StructuralUnit;

/**
 * Шаблон створення підрозділу: створює сам підрозділ, призначає йому голову
 * і наповнює його елементами за допомогою створювача нижчого рівня.
 *
 * @param <U> тип підрозділу
 * @param <M> тип елементів підрозділу
 */
public abstract class UnitCreator<U extends StructuralUnit<M>, M> implements Creator<U> {

    protected final HumanCreator humanCreator;
    private final int defaultMemberCount;

    protected UnitCreator(HumanCreator humanCreator, int defaultMemberCount) {
        if (defaultMemberCount < 1) {
            throw new IllegalArgumentException("Підрозділ має містити хоча б один елемент");
        }
        this.humanCreator = humanCreator;
        this.defaultMemberCount = defaultMemberCount;
    }

    /** Створює підрозділ, усі складові якого генеруються автоматично. */
    @Override
    public U create(String name) {
        return create(UnitPlan.of(name));
    }

    /** Створює підрозділ згідно з планом. */
    public U create(UnitPlan plan) {
        U unit = instantiate(plan.name(), humanCreator.create());
        if (plan.hasParts()) {
            for (UnitPlan part : plan.parts()) {
                unit.addMember(createMember(part));
            }
        } else {
            for (int i = 1; i <= defaultMemberCount; i++) {
                unit.addMember(createMember(UnitPlan.of(defaultMemberName(unit, i))));
            }
        }
        return unit;
    }

    /** Створює порожній об'єкт підрозділу. */
    protected abstract U instantiate(String name, Human head);

    /** Створює один елемент підрозділу через створювач нижчого рівня. */
    protected abstract M createMember(UnitPlan memberPlan);

    /** Назва елемента за замовчуванням, наприклад "Кафедра №2". */
    protected abstract String defaultMemberName(U unit, int index);
}
