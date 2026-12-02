package saver;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class FileSaver {
    public static <T> void appendToFile(List<T> data, String filePath) {
        if (data == null || data.isEmpty()) {
            System.out.println("Список пуст, сохранять нечего.");
            return;
        }

        try (FileWriter writer = new FileWriter(filePath, true)) {

            writer.write("\n--- Сохранение от " + LocalDateTime.now() + " ---\n");

            for (T item : data) {
                writer.write(item + "\n");
            }

            writer.write("--------------------------------------------------\n");

            System.out.println("Данные успешно добавлены в файл: " + filePath);

        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
