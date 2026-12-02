package validator;

import menu.ConsoleColors;

import java.util.Scanner;
import java.util.function.Predicate;

public class InputValidator {
    private InputValidator() {}

    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println(ConsoleColors.red("Ошибка: пустой ввод. Попробуйте снова."));
                continue;
            }
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.printf(ConsoleColors.red("Ошибка: число должно быть в диапазоне от %d до %d.%n"), min, max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColors.red("Ошибка: нужно ввести целое число."));
            }
        }
    }

    public static double readDouble(Scanner scanner, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            if (line.isEmpty()) {
                System.out.println(ConsoleColors.red("Ошибка: пустой ввод."));
                continue;
            }
            try {
                double value = Double.parseDouble(line);
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println(ConsoleColors.red("Ошибка: некорректное число."));
                    continue;
                }
                if (value < min || value > max) {
                    System.out.printf(ConsoleColors.red("Ошибка: число должно быть в диапазоне от %.2f до %.2f.%n"), min, max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColors.red("Ошибка: нужно ввести число (например, 24.5)."));
            }
        }
    }

    public static int readPositiveInt(Scanner scanner, String prompt, int min) {
        return readInt(scanner, prompt, min, Integer.MAX_VALUE);
    }

    public static String readNonEmptyLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println(ConsoleColors.red("Ошибка: строка не должна быть пустой."));
        }
    }

    public static void waitForEnter(Scanner scanner, String prompt) {
        System.out.println(prompt);
        scanner.nextLine();
    }

    public static String readValidatedLine(Scanner scanner, String prompt, Predicate<String> validator, String errorMessage) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println(ConsoleColors.red("Ошибка: пустой ввод."));
                continue;
            }
            if (validator.test(line)) {
                return line;
            }
            System.out.println(errorMessage);
        }
    }

    // ---------------------------- File ---------------------------------

    public static int parseRange(String raw, String fieldName, int min, int max) {
        int value;
        try {
            value = Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + ": ожидалось целое число, получено '" + raw + "'");
        }
        if (value < min || value > max) {
            throw new IllegalArgumentException(String.format("%s: значение %d вне диапазона [%d; %d]", fieldName, value, min, max));
        }
        return value;
    }

    public static double parseRange(String raw, String fieldName, double min, double max) {
        double value;
        try {
            value = Double.parseDouble(raw.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + ": ожидалось число, получено '" + raw + "'");
        }
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException(fieldName + ": некорректное число '" + raw + "'");
        }
        if (value < min || value > max) {
            throw new IllegalArgumentException(String.format("%s: значение %.2f вне диапазона [%.2f; %.2f]",
                    fieldName, value, min, max));
        }
        return value;
    }

    public static String parseNonEmpty(String raw, String fieldName) {
        String value = raw.trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + ": пустое значение");
        }
        return value;
    }
}
