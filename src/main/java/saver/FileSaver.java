package saver;

import counter.CounterResult;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FileSaver {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public static <T> void appendToFile(List<T> data, String filePath) {
        if (data == null || data.isEmpty()) {
            System.out.println("Список пуст, сохранять нечего.");
            return;
        }

        try (FileWriter writer = new FileWriter(filePath, true)) {

            writer.write("\n--- Сохранение от " + LocalDateTime.now().format(FORMATTER) + " ---\n");

            for (T item : data) {
                writer.write(item + "\n");
            }

            writer.write("--------------------------------------------------\n");

            System.out.println("Данные успешно добавлены в файл: " + filePath);

        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }

    public static void appendCounterResult(CounterResult result, String filePath) {
        if (result == null || result.getElement().isEmpty()) {
            System.out.println("Результата нет, сохранять нечего.");
            return;
        }

        try (FileWriter writer = new FileWriter(filePath, true)) {

            writer.write("\n--- Результат многопоточного поиска от " + LocalDateTime.now().format(FORMATTER) + " ---\n");

            writer.write("Элемент: " + result.getElement() + "\n");
            writer.write("Количество вхождений: " + result.getCount() + "\n");

            writer.write("--------------------------------------------------\n");

            System.out.println("Данные успешно добавлены в файл: " + filePath);

        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
