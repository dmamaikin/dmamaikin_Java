package ua.dmamaikin.university;

import ua.dmamaikin.university.controller.DepartmentCreator;
import ua.dmamaikin.university.controller.FacultyCreator;
import ua.dmamaikin.university.controller.GroupCreator;
import ua.dmamaikin.university.controller.HumanCreator;
import ua.dmamaikin.university.controller.StudentCreator;
import ua.dmamaikin.university.controller.UniversityCreator;
import ua.dmamaikin.university.controller.UnitPlan;
import ua.dmamaikin.university.model.StructuralUnit;
import ua.dmamaikin.university.model.University;

/**
 * Лабораторна робота 3. ООП.
 * Точка входу: створює типовий університет і виводить його структуру.
 */
public class Run {

    private static final int STUDENTS_PER_GROUP = 4;
    private static final int GROUPS_PER_DEPARTMENT = 2;
    private static final int DEPARTMENTS_PER_FACULTY = 2;
    private static final int FACULTIES_PER_UNIVERSITY = 2;

    public static void main(String[] args) {
        University university = createTypycalUniversity();
        printUnit(university, 0);
    }

    /** Будує ланцюжок створювачів: кожен наступний використовує створювач нижчого рівня. */
    public static UniversityCreator buildUniversityCreator(HumanCreator humans) {
        StudentCreator students = new StudentCreator(humans, "ЗК");
        GroupCreator groups = new GroupCreator(humans, students, STUDENTS_PER_GROUP);
        DepartmentCreator departments = new DepartmentCreator(humans, groups, GROUPS_PER_DEPARTMENT);
        FacultyCreator faculties = new FacultyCreator(humans, departments, DEPARTMENTS_PER_FACULTY);
        return new UniversityCreator(humans, faculties, FACULTIES_PER_UNIVERSITY);
    }

    /** Створює типовий університет з реальними назвами факультетів і кафедр. */
    public static University createTypycalUniversity() {
        UnitPlan plan = UnitPlan.of("Київський політехнічний університет",
                UnitPlan.of("Факультет інформатики та обчислювальної техніки",
                        UnitPlan.of("Кафедра програмної інженерії"),
                        UnitPlan.of("Кафедра комп'ютерних наук")),
                UnitPlan.of("Факультет електроніки",
                        UnitPlan.of("Кафедра мікроелектроніки"),
                        UnitPlan.of("Кафедра радіотехнічних систем")),
                UnitPlan.of("Економічний факультет",
                        UnitPlan.of("Кафедра фінансів"),
                        UnitPlan.of("Кафедра маркетингу")));

        return buildUniversityCreator(new HumanCreator()).create(plan);
    }

    /** Рекурсивно виводить підрозділ і все, що в нього входить. */
    private static void printUnit(StructuralUnit<?> unit, int level) {
        String indent = "    ".repeat(level);
        System.out.println(indent + unit + " — " + unit.headTitle().toLowerCase() + ": " + unit.getHead().fullName());
        for (Object member : unit.getMembers()) {
            if (member instanceof StructuralUnit<?> child) {
                printUnit(child, level + 1);
            } else {
                System.out.println(indent + "    • " + member);
            }
        }
    }
}
