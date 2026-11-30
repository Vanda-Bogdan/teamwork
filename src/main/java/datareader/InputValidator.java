package datareader;

public final class InputValidator {

    private InputValidator() {
    }

    public static void validateDisplay(String model, double diagonal, int refreshRate) {
        requireText(model, "Модель дисплея");
        requirePositive(diagonal, "Диагональ");
        requirePositive(refreshRate, "Частота обновления");
    }

    public static void validateAutomobile(String model, double enginePower, int year) {
        requireText(model, "Модель автомобиля");
        requirePositive(enginePower, "Мощность двигателя");
        requirePositive(year, "Год производства");
    }

    public static void validateProduct(String name, double price, int quantity) {
        requireText(name, "Название продукта");
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Цена должна быть конечным неотрицательным числом.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным.");
        }
    }

    private static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Заполните поле «" + field + "».");
        }
    }

    private static void requirePositive(double value, String field) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new IllegalArgumentException("Поле «" + field + "» должно содержать конечное положительное число.");
        }
    }
}
