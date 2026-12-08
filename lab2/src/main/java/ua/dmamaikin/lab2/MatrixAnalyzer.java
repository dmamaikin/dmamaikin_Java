package ua.dmamaikin.lab2;

import java.util.OptionalDouble;
import java.util.Random;
import java.util.Scanner;

/**
 * Лабораторна робота 2. Основи.
 * Створення матриці цілих чисел (з клавіатури або випадково) розміром не більше 20x20,
 * пошук мінімального та максимального елементів, середнє арифметичне та середнє геометричне.
 */
public class MatrixAnalyzer {

    /** Максимально допустима ширина та висота матриці. */
    private static final int MAX_DIMENSION = 20;

    /** Нижня межа випадкових чисел (включно). */
    private static final int RANDOM_LOWER_BOUND = 1;
    /** Верхня межа випадкових чисел (включно). */
    private static final int RANDOM_UPPER_BOUND = 250;

    private static final int FILL_FROM_KEYBOARD = 1;
    private static final int FILL_RANDOMLY = 2;

    private static final Scanner INPUT = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    /** Елемент матриці разом з його позицією. */
    private record Cell(int value, int row, int column) {
        @Override
        public String toString() {
            return value + " (рядок " + (row + 1) + ", стовпець " + (column + 1) + ")";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Робота з матрицею цілих чисел ===");
        int[][] matrix = buildMatrix();
        printMatrix(matrix);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Ваш вибір: ", 0, 6);
            switch (choice) {
                case 1 -> printMatrix(matrix);
                case 2 -> System.out.println("Мінімальний елемент: " + findMinimum(matrix));
                case 3 -> System.out.println("Максимальний елемент: " + findMaximum(matrix));
                case 4 -> System.out.printf("Середнє арифметичне: %.3f%n", arithmeticMean(matrix));
                case 5 -> printGeometricMean(matrix);
                case 6 -> {
                    matrix = buildMatrix();
                    printMatrix(matrix);
                }
                default -> running = false;
            }
        }
        System.out.println("Роботу завершено.");
    }

    // ---------------------------------------------------------------- створення матриці

    private static int[][] buildMatrix() {
        int rows = readInt("Висота матриці (1.." + MAX_DIMENSION + "): ", 1, MAX_DIMENSION);
        int columns = readInt("Ширина матриці (1.." + MAX_DIMENSION + "): ", 1, MAX_DIMENSION);
        int mode = readInt("Як заповнити матрицю? " + FILL_FROM_KEYBOARD + " - з клавіатури, "
                + FILL_RANDOMLY + " - випадковими числами: ", FILL_FROM_KEYBOARD, FILL_RANDOMLY);

        return mode == FILL_FROM_KEYBOARD
                ? fillFromKeyboard(rows, columns)
                : fillRandomly(rows, columns);
    }

    private static int[][] fillFromKeyboard(int rows, int columns) {
        int[][] matrix = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = readInt("a[" + (i + 1) + "][" + (j + 1) + "] = ",
                        Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
        return matrix;
    }

    private static int[][] fillRandomly(int rows, int columns) {
        int[][] matrix = new int[rows][columns];
        for (int[] row : matrix) {
            for (int j = 0; j < columns; j++) {
                row[j] = RANDOM.nextInt(RANDOM_LOWER_BOUND, RANDOM_UPPER_BOUND + 1);
            }
        }
        return matrix;
    }

    // ---------------------------------------------------------------- обчислення

    private static Cell findMinimum(int[][] matrix) {
        Cell best = new Cell(matrix[0][0], 0, 0);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] < best.value()) {
                    best = new Cell(matrix[i][j], i, j);
                }
            }
        }
        return best;
    }

    private static Cell findMaximum(int[][] matrix) {
        Cell best = new Cell(matrix[0][0], 0, 0);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] > best.value()) {
                    best = new Cell(matrix[i][j], i, j);
                }
            }
        }
        return best;
    }

    private static double arithmeticMean(int[][] matrix) {
        long sum = 0;   // long, щоб уникнути переповнення int
        for (int[] row : matrix) {
            for (int value : row) {
                sum += value;
            }
        }
        return (double) sum / countElements(matrix);
    }

    /**
     * Середнє геометричне визначене лише для додатних чисел.
     * Рахуємо через логарифми, щоб добуток не переповнився: G = exp( (ln a1 + ... + ln an) / n ).
     */
    private static OptionalDouble geometricMean(int[][] matrix) {
        double logSum = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                if (value <= 0) {
                    return OptionalDouble.empty();
                }
                logSum += Math.log(value);
            }
        }
        return OptionalDouble.of(Math.exp(logSum / countElements(matrix)));
    }

    private static int countElements(int[][] matrix) {
        return matrix.length * matrix[0].length;
    }

    // ---------------------------------------------------------------- виведення

    private static void printGeometricMean(int[][] matrix) {
        OptionalDouble result = geometricMean(matrix);
        if (result.isPresent()) {
            System.out.printf("Середнє геометричне: %.3f%n", result.getAsDouble());
        } else {
            System.out.println("Середнє геометричне не визначене: у матриці є нульові або від'ємні елементи.");
        }
    }

    private static void printMatrix(int[][] matrix) {
        System.out.println("Матриця " + matrix.length + " x " + matrix[0].length + ":");
        for (int[] row : matrix) {
            StringBuilder line = new StringBuilder();
            for (int value : row) {
                line.append(String.format("%7d", value));
            }
            System.out.println(line);
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1 - показати матрицю");
        System.out.println("2 - мінімальний елемент");
        System.out.println("3 - максимальний елемент");
        System.out.println("4 - середнє арифметичне");
        System.out.println("5 - середнє геометричне");
        System.out.println("6 - створити нову матрицю");
        System.out.println("0 - вихід");
    }

    // ---------------------------------------------------------------- клавіатура

    /** Зчитує ціле число з клавіатури, доки користувач не введе коректне значення в межах [min; max]. */
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!INPUT.hasNext()) {
                throw new IllegalStateException("Введення завершено");
            }
            if (INPUT.hasNextInt()) {
                int value = INPUT.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Число має бути в межах від " + min + " до " + max + ".");
            } else {
                System.out.println("'" + INPUT.next() + "' не є цілим числом. Спробуйте ще раз.");
            }
        }
    }
}
