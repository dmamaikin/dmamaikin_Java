package ua.dmamaikin.university.controller;

import ua.dmamaikin.university.model.Department;
import ua.dmamaikin.university.model.Faculty;
import ua.dmamaikin.university.model.Human;

/** Створює факультет з кафедрами (використовує {@link DepartmentCreator}). */
public class FacultyCreator extends UnitCreator<Faculty, Department> {

    private final DepartmentCreator departmentCreator;

    public FacultyCreator(HumanCreator humanCreator, DepartmentCreator departmentCreator, int departmentsPerFaculty) {
        super(humanCreator, departmentsPerFaculty);
        this.departmentCreator = departmentCreator;
    }

    @Override
    protected Faculty instantiate(String name, Human head) {
        return new Faculty(name, head);
    }

    @Override
    protected Department createMember(UnitPlan memberPlan) {
        return departmentCreator.create(memberPlan);
    }

    @Override
    protected String defaultMemberName(Faculty unit, int index) {
        return "Кафедра загальної підготовки №" + index;
    }
}
