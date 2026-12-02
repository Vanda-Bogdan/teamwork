package datareader;

import model.display.DisplayBuilder;
import validator.InputValidator;

import java.util.Scanner;

public class DisplayConsoleReader implements ConsoleReader<DisplayBuilder> {

    private final Scanner scanner;

    public DisplayConsoleReader(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void readData(DisplayBuilder builder) {
        String model = InputValidator.readNonEmptyLine(scanner, "Введите модель: ");
        double diagonal = InputValidator.readDouble(scanner, "Введите диагональ (дюймы, 1–100): ", 1.0, 100.0);
        int refreshRate = InputValidator.readInt(scanner, "Введите частоту обновления (Гц, 30–1000): ", 30, 1000);

        builder.setModel(model)
                .setDiagonal(diagonal)
                .setRefreshRate(refreshRate);
    }
}
