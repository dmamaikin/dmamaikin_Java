package ua.dmamaikin.university.storage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.dmamaikin.university.controller.DepartmentCreator;
import ua.dmamaikin.university.controller.FacultyCreator;
import ua.dmamaikin.university.controller.GroupCreator;
import ua.dmamaikin.university.controller.HumanCreator;
import ua.dmamaikin.university.controller.StudentCreator;
import ua.dmamaikin.university.controller.UniversityCreator;
import ua.dmamaikin.university.model.Department;
import ua.dmamaikin.university.model.Faculty;
import ua.dmamaikin.university.model.Group;
import ua.dmamaikin.university.model.University;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JsonManagerTest {

    /** У кожному підрозділі — по два підрозділи нижчого рівня. */
    private static final int PARTS_IN_EACH_UNIT = 2;

    @TempDir
    Path tempDir;

    private JsonManager jsonManager;
    private University oldUniversity;

    @BeforeEach
    void setUp() {
        jsonManager = new JsonManager();

        HumanCreator humans = new HumanCreator();
        StudentCreator students = new StudentCreator(humans, "ТЕСТ");
        GroupCreator groups = new GroupCreator(humans, students, PARTS_IN_EACH_UNIT);
        DepartmentCreator departments = new DepartmentCreator(humans, groups, PARTS_IN_EACH_UNIT);
        FacultyCreator faculties = new FacultyCreator(humans, departments, PARTS_IN_EACH_UNIT);
        UniversityCreator universities = new UniversityCreator(humans, faculties, PARTS_IN_EACH_UNIT);

        oldUniversity = universities.create("Тестовий університет");
    }

    @Test
    void oldUniversityHasTwoPartsOnEveryLevel() {
        assertEquals(PARTS_IN_EACH_UNIT, oldUniversity.size());
        for (Faculty faculty : oldUniversity.getMembers()) {
            assertEquals(PARTS_IN_EACH_UNIT, faculty.size());
            for (Department department : faculty.getMembers()) {
                assertEquals(PARTS_IN_EACH_UNIT, department.size());
                for (Group group : department.getMembers()) {
                    assertEquals(PARTS_IN_EACH_UNIT, group.size());
                }
            }
        }
    }

    @Test
    void universityWrittenToJsonFileAndReadBackIsEqual() throws IOException {
        Path file = tempDir.resolve("university.json");

        jsonManager.writeToFile(oldUniversity, file);
        assertTrue(Files.exists(file), "JSON-файл має бути створений");

        University newUniversity = jsonManager.readFromFile(file);

        assertNotSame(oldUniversity, newUniversity);
        assertTrue(newUniversity.equals(oldUniversity),
                "Університет, відновлений з JSON, має дорівнювати початковому");
        assertEquals(oldUniversity, newUniversity);
    }

    @Test
    void jsonStringRoundTrip() throws IOException {
        String json = jsonManager.toJson(oldUniversity);
        assertEquals(oldUniversity, jsonManager.fromJson(json));
    }
}
