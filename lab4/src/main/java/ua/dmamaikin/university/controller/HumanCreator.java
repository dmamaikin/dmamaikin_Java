package ua.dmamaikin.university.controller;

import ua.dmamaikin.university.model.Human;
import ua.dmamaikin.university.model.Sex;

import java.util.List;
import java.util.Random;

/** Створює людей з випадковими (але правдоподібними) українськими ПІБ. */
public class HumanCreator {

    private static final List<String> MALE_NAMES = List.of(
            "Андрій", "Богдан", "Василь", "Григорій", "Данило", "Євген", "Захар", "Ігор", "Кирило", "Любомир",
            "Микола", "Остап", "Петро", "Ростислав", "Святослав", "Тимофій", "Устим", "Федір", "Ярослав");
    private static final List<String> FEMALE_NAMES = List.of(
            "Аліна", "Божена", "Валентина", "Галина", "Дана", "Євгенія", "Зоряна", "Іванна", "Людмила", "Мирослава",
            "Надія", "Олеся", "Роксолана", "Світлана", "Тетяна", "Уляна", "Христина", "Ярина");
    /** Прізвища, що однаково звучать для чоловіків і жінок. */
    private static final List<String> LAST_NAMES = List.of(
            "Білоус", "Вакуленко", "Гуменюк", "Дорошенко", "Єрмоленко", "Заїка", "Іваненко", "Карпенко", "Литвиненко",
            "Мазепа", "Назаренко", "Онищенко", "Пилипчук", "Рибак", "Семенюк", "Тимошенко", "Ульяненко", "Фесенко",
            "Цибуленко", "Чорновол", "Шаповал", "Юрченко", "Ярмоленко");
    /** Імена батьків, з яких утворюється по батькові. */
    private static final List<String[]> PATRONYMICS = List.of(
            new String[]{"Олександрович", "Олександрівна"},
            new String[]{"Віталійович", "Віталіївна"},
            new String[]{"Сергійович", "Сергіївна"},
            new String[]{"Михайлович", "Михайлівна"},
            new String[]{"Степанович", "Степанівна"},
            new String[]{"Олегович", "Олегівна"},
            new String[]{"Романович", "Романівна"},
            new String[]{"Тарасович", "Тарасівна"});

    private final Random random;

    public HumanCreator() {
        this(new Random());
    }

    /** Конструктор з власним генератором (наприклад, з фіксованим seed для відтворюваності). */
    public HumanCreator(Random random) {
        this.random = random;
    }

    public Human create() {
        return create(randomSex());
    }

    public Human create(Sex sex) {
        return new Human(firstName(sex), lastName(), patronymic(sex), sex);
    }

    Sex randomSex() {
        return random.nextBoolean() ? Sex.MALE : Sex.FEMALE;
    }

    String firstName(Sex sex) {
        return pick(sex == Sex.MALE ? MALE_NAMES : FEMALE_NAMES);
    }

    String lastName() {
        return pick(LAST_NAMES);
    }

    String patronymic(Sex sex) {
        String[] pair = pick(PATRONYMICS);
        return sex == Sex.MALE ? pair[0] : pair[1];
    }

    private <T> T pick(List<T> values) {
        return values.get(random.nextInt(values.size()));
    }
}
