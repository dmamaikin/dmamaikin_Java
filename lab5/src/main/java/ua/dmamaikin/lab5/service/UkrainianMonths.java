package ua.dmamaikin.lab5.service;

import java.time.Month;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/** Українські назви місяців і розпізнавання місяця з введеного рядка. */
public final class UkrainianMonths {

    private static final List<String> NOMINATIVE = List.of(
            "січень", "лютий", "березень", "квітень", "травень", "червень",
            "липень", "серпень", "вересень", "жовтень", "листопад", "грудень");

    /** Форма "у ...": у січні, у лютому ... */
    private static final List<String> LOCATIVE = List.of(
            "січні", "лютому", "березні", "квітні", "травні", "червні",
            "липні", "серпні", "вересні", "жовтні", "листопаді", "грудні");

    private UkrainianMonths() {
    }

    public static String name(Month month) {
        return NOMINATIVE.get(month.ordinal());
    }

    public static String inMonth(Month month) {
        return "у " + LOCATIVE.get(month.ordinal());
    }

    /**
     * Розпізнає місяць за номером (1-12) або за назвою / її початком (мінімум 3 літери):
     * "6", "червень", "черв", "Жовтень".
     */
    public static Optional<Month> parse(String input) {
        if (input == null || input.isBlank()) {
            return Optional.empty();
        }
        String text = input.strip().toLowerCase(Locale.ROOT);

        if (text.chars().allMatch(Character::isDigit)) {
            int number = Integer.parseInt(text);
            return number >= 1 && number <= 12 ? Optional.of(Month.of(number)) : Optional.empty();
        }
        if (text.length() < 3) {
            return Optional.empty();
        }
        for (int i = 0; i < NOMINATIVE.size(); i++) {
            if (NOMINATIVE.get(i).startsWith(text)) {
                return Optional.of(Month.of(i + 1));
            }
        }
        return Optional.empty();
    }
}
