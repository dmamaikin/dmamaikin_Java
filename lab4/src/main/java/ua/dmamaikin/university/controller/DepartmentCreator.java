package ua.dmamaikin.university.controller;

import ua.dmamaikin.university.model.Department;
import ua.dmamaikin.university.model.Group;
import ua.dmamaikin.university.model.Human;

/** Створює кафедру з групами (використовує {@link GroupCreator}). */
public class DepartmentCreator extends UnitCreator<Department, Group> {

    private final GroupCreator groupCreator;

    public DepartmentCreator(HumanCreator humanCreator, GroupCreator groupCreator, int groupsPerDepartment) {
        super(humanCreator, groupsPerDepartment);
        this.groupCreator = groupCreator;
    }

    @Override
    protected Department instantiate(String name, Human head) {
        return new Department(name, head);
    }

    @Override
    protected Group createMember(UnitPlan memberPlan) {
        return groupCreator.create(memberPlan);
    }

    /** Шифр групи: абревіатура кафедри + порядковий номер, наприклад "ПІ-24-1". */
    @Override
    protected String defaultMemberName(Department unit, int index) {
        return abbreviation(unit.getName()) + "-24-" + index;
    }

    private static String abbreviation(String departmentName) {
        StringBuilder result = new StringBuilder();
        for (String word : departmentName.split("\\s+")) {
            if (word.length() > 2 && !word.equalsIgnoreCase("кафедра")) {
                result.append(Character.toUpperCase(word.charAt(0)));
            }
        }
        return result.isEmpty() ? "ГР" : result.toString();
    }
}
