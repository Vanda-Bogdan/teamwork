package menu;

import model.automobile.Automobile;
import model.display.Display;
import model.product.Product;
import sorter.SortChoice;
import validator.InputValidator;

import java.util.Comparator;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner;

    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void printMainMenu() {
        System.out.println("Выберите класс:");
        System.out.println("1. Display");
        System.out.println("2. Automobile");
        System.out.println("3. Product");
        System.out.println("0. Выход");
    }


    public int chooseInputMethod() {
        System.out.println("Выберите способ получения данных:");
        System.out.println("1. Вручную");
        System.out.println("2. Случайно");
        System.out.println("3. Из файла");
        return InputValidator.readInt(scanner, "Ваш выбор: ", 1, 3);
    }

    public boolean askSaveToFile() {
        int choice = InputValidator.readInt(scanner, "\nСохранить отсортированные данные в файл? (1 - Да, 0 - Нет): ",
                0, 1);
        return (choice == 1);
    }

    public SortChoice<Display> chooseDisplaySort() {
        System.out.println("\nВыберите способ сортировки Display:");
        System.out.println("1. По умолчанию (Модель -> Диагональ -> Частота)");
        System.out.println("2. По модели (А-Я)");
        System.out.println("3. По диагонали");
        System.out.println("4. По частоте обновления");
        System.out.println("5. [Доп. 1] Сортировка по полю \"Частота обновления\"");

        int choice = Integer.parseInt(scanner.nextLine());
        return switch (choice) {
            case 1 -> SortChoice.normal(Display.DEFAULT_SORT);
            case 2 -> SortChoice.normal(Display.BY_MODEL);
            case 3 -> SortChoice.normal(Display.BY_DIAGONAL);
            case 4 -> SortChoice.normal(Display.BY_REFRESH_RATE);
            case 5 -> SortChoice.onlyEven(Display.BY_REFRESH_RATE, d -> d.getRefreshRate() % 2 == 0);
            default -> {
                System.out.println("Неверный выбор.");
                yield null;
            }
        };
    }

    public SortChoice<Automobile> chooseAutomobileSort() {
        System.out.println("\nВыберите способ сортировки Automobile:");
        System.out.println("1. По умолчанию (Модель -> Год -> Мощность)");
        System.out.println("2. По модели (А-Я)");
        System.out.println("3. По году");
        System.out.println("4. По мощности");
        System.out.println("5. [Доп. 1] Сортировка по полю \"Год\"");

        int choice = Integer.parseInt(scanner.nextLine());
        return switch (choice) {
            case 1 -> SortChoice.normal(Automobile.DEFAULT_SORT);
            case 2 -> SortChoice.normal(Automobile.BY_MODEL);
            case 3 -> SortChoice.normal(Automobile.BY_YEAR);
            case 4 -> SortChoice.normal(Automobile.BY_POWER);
            case 5 -> SortChoice.onlyEven(Automobile.BY_YEAR, a -> a.getYear() % 2 == 0);
            default -> {
                System.out.println("Неверный выбор.");
                yield null;
            }
        };
    }

    public SortChoice<Product> chooseProductSort() {
        System.out.println("\nВыберите способ сортировки Product:");
        System.out.println("1. По умолчанию (Название -> Цена -> Количество)");
        System.out.println("2. По названию (А-Я)");
        System.out.println("3. По цене");
        System.out.println("4. По количеству");
        System.out.println("5. [Доп. 1] Сортировка по полю \"Количество\"");

        int choice = Integer.parseInt(scanner.nextLine());
        return switch (choice) {
            case 1 -> SortChoice.normal(Product.DEFAULT_SORT);
            case 2 -> SortChoice.normal(Product.BY_NAME);
            case 3 -> SortChoice.normal(Product.BY_PRICE);
            case 4 -> SortChoice.normal(Product.BY_QUANTITY);
            case 5 -> SortChoice.onlyEven(Product.BY_QUANTITY, p -> p.getQuantity() % 2 == 0);
            default -> {
                System.out.println("Неверный выбор.");
                yield null;
            }
        };
    }
}
