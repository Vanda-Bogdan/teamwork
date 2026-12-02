import counter.CounterResult;
import getdata.*;
import menu.*;
import datareader.ConsoleReader;
import model.EntityBuilder;
import saver.FileSaver;
import sorter.SortChoice;
import sorter.Sorter;

import java.io.UncheckedIOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import counter.MultithreadedCounter;
import validator.InputValidator;

import java.util.concurrent.ExecutionException;

import javax.swing.*;
import java.io.File;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            Menu menu = new Menu(scanner);

            boolean isRunning = true;
            while (isRunning) {

                menu.printMainMenu();

                int choice = InputValidator.readInt(scanner, "Ваш выбор: ", 0, 3);

                switch (choice) {
                    case 0 -> {
                        isRunning = false;
                    }
                    case 1 -> {
                        processEntity(new DisplayConfig(), menu, scanner);
                    }
                    case 2 -> {
                        processEntity(new AutomobileConfig(), menu, scanner);
                    }
                    case 3 -> {
                        processEntity(new ProductConfig(), menu, scanner);
                    }
                    default -> {
                        System.out.println(ConsoleColors.red("Неверный выбор."));
                        return;
                    }
                }
            }
        }
    }

    private static <T, B extends EntityBuilder<T>> void processEntity(EntityConfig<T, B> config, Menu menu, Scanner scanner) {
        int dataChoice = menu.chooseInputMethod();

        int size = 0;
        if (dataChoice == 1 || dataChoice == 2) {
            System.out.print("Введите количество объектов: ");
            size = InputValidator.readPositiveInt(scanner, "Введите количество объектов (>= 1): ", 1);
        }

        DataProvider<T> provider = new DataProvider<>();
        GetDataStrategy<T> strategy;

        B builder = config.createBuilder();

        switch (dataChoice) {
            case 1 -> {
                ConsoleReader<B> reader = config.createConsoleReader(scanner);
                strategy = new ManualDataStrategy<>(builder, reader, size);
            }
            case 2 -> {
                Consumer<B> randomizer = config.createRandomizer(builder);
                strategy = new RandomDataStrategy<>(builder, randomizer, size);
            }
            case 3 -> {
                System.out.println("Открывается окно выбора файла...");
                Path path = chooseFileViaWindowsDialog();

                if (path == null) {
                    System.out.println("Выбор файла отменен. Возврат в меню.");
                    return;
                }

                System.out.println("Выбран файл: " + path.toAbsolutePath());
                System.out.println("Чтение данных...");

                strategy = new FileDataStrategy<>(builder, config::createFileReader, path);
            }
            default -> {
                System.out.println(ConsoleColors.red("Неверный выбор."));
                return;
            }
        }

        provider.setStrategy(strategy);
        List<T> data;
        try {
            data = provider.getData();
        } catch (IllegalArgumentException e) {
            System.out.println(ConsoleColors.red("Ошибка в файле: " + e.getMessage()));
            System.out.println("\nНажмите Enter, чтобы вернуться в меню...");
            scanner.nextLine();
            return;
        } catch (UncheckedIOException e) {
            System.out.println(ConsoleColors.red(e.getMessage()));
            System.out.println("\nНажмите Enter, чтобы вернуться в меню...");
            scanner.nextLine();
            return;
        }

        SortChoice<T> sortChoice = config.chooseSort(menu);
        if (sortChoice == null) {
            return;
        }
        sortChoice.applyTo(data);;

        System.out.println("\n--- Результат ---");
        data.forEach(item -> System.out.println(item.toString()));

        if (menu.askSaveToFile()) {
            String fileName = "output.txt";
            FileSaver.appendToFile(data, fileName);
        }

        CounterResult countResult = multiThreadCount(data, scanner);

        InputValidator.waitForEnter(scanner, "\nНажмите Enter, чтобы вернуться в меню...");
    }

    private static <T> CounterResult multiThreadCount(List<T> data, Scanner scanner) {
        if (!data.isEmpty()) {

            try {
                int index = InputValidator.readInt(scanner, "\n[Доп. задание 4] Введите номер элемента для подсчёта (от 1 до " + data.size() + "): ",
                        1, data.size());

                T target = data.get(index - 1);

                long count = MultithreadedCounter.countOccurrences(data, target);

                System.out.println("\n--- Многопоточный подсчёт ---");
                System.out.println("Выбранный элемент: " + target);
                System.out.println("Количество вхождений: " + count);

                return new CounterResult(count, target.toString());

            } catch (NumberFormatException e) {
                System.out.println("Необходимо ввести целое число.");
                return new CounterResult();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Подсчёт был прерван.");
                return new CounterResult();
            }
        }

        return new CounterResult();
    }

    private static Path chooseFileViaWindowsDialog() {
        final Path[] resultPath = {null};

        try {
            SwingUtilities.invokeAndWait(() -> {
                JFrame parentFrame = new JFrame();
                parentFrame.setAlwaysOnTop(true);
                parentFrame.setUndecorated(true);
                parentFrame.setVisible(true);
                parentFrame.setLocationRelativeTo(null);

                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Выберите файл с данными");
                fileChooser.setCurrentDirectory(new File("src/main/resources/input"));

                int result = fileChooser.showOpenDialog(parentFrame);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    resultPath[0] = selectedFile.toPath();
                }

                parentFrame.dispose();
            });
        } catch (InterruptedException | java.lang.reflect.InvocationTargetException e) {
            System.err.println("Ошибка при открытии окна выбора файла: " + e.getMessage());
            return null;
        }

        return resultPath[0];
    }
}