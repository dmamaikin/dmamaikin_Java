package ua.dmamaikin.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Абстрактний структурний підрозділ університету.
 * Кожен підрозділ має назву, голову (керівника) та список підлеглих елементів типу M.
 *
 * @param <M> тип елементів, з яких складається підрозділ (факультети, кафедри, групи, студенти)
 */
public abstract class StructuralUnit<M> {

    private String name;
    private Human head;
    private List<M> members = new ArrayList<>();

    /** Порожній конструктор потрібен Jackson для відновлення об'єкта з JSON. */
    protected StructuralUnit() {
    }

    protected StructuralUnit(String name, Human head) {
        this.name = name;
        this.head = head;
    }

    /** Назва типу підрозділу для виведення ("Факультет", "Кафедра" ...). */
    public abstract String unitType();

    /** Як називається посада голови цього підрозділу. */
    public abstract String headTitle();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Human getHead() {
        return head;
    }

    public void setHead(Human head) {
        this.head = head;
    }

    public List<M> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public void addMember(M member) {
        members.add(Objects.requireNonNull(member));
    }

    public boolean removeMember(M member) {
        return members.remove(member);
    }

    public int size() {
        return members.size();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        StructuralUnit<?> unit = (StructuralUnit<?>) other;
        return Objects.equals(name, unit.name)
                && Objects.equals(head, unit.head)
                && Objects.equals(members, unit.members);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, head, members);
    }

    @Override
    public String toString() {
        return unitType() + " \"" + name + "\"";
    }
}
