package ua.dmamaikin.lab5.service;

import org.junit.jupiter.api.Test;

import java.time.Month;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UkrainianMonthsTest {

    @Test
    void parsesNumbers() {
        assertEquals(Optional.of(Month.JANUARY), UkrainianMonths.parse("1"));
        assertEquals(Optional.of(Month.DECEMBER), UkrainianMonths.parse(" 12 "));
    }

    @Test
    void parsesNamesAndPrefixes() {
        assertEquals(Optional.of(Month.JUNE), UkrainianMonths.parse("Червень"));
        assertEquals(Optional.of(Month.OCTOBER), UkrainianMonths.parse("жовт"));
        assertEquals(Optional.of(Month.NOVEMBER), UkrainianMonths.parse("лис"));
    }

    @Test
    void rejectsWrongInput() {
        assertTrue(UkrainianMonths.parse("13").isEmpty());
        assertTrue(UkrainianMonths.parse("0").isEmpty());
        assertTrue(UkrainianMonths.parse("ab").isEmpty());
        assertTrue(UkrainianMonths.parse("hello").isEmpty());
        assertTrue(UkrainianMonths.parse("").isEmpty());
    }

    @Test
    void buildsLocativeForm() {
        assertEquals("у червні", UkrainianMonths.inMonth(Month.JUNE));
    }
}
