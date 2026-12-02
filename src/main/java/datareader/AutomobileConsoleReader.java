package datareader;

import model.automobile.AutomobileBuilder;
import validator.InputValidator;

import java.util.Scanner;

public class AutomobileConsoleReader implements ConsoleReader<AutomobileBuilder> {

    private final Scanner scanner;

    public AutomobileConsoleReader(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void readData(AutomobileBuilder builder) {
        String model = InputValidator.readNonEmptyLine(scanner, "Введите модель автомобиля: ");
        double enginePower = InputValidator.readDouble(scanner, "Введите мощность двигателя (л.с., 0.1–2000): ", 0.1, 2000.0);
        int year = InputValidator.readInt(scanner, "Введите год производства (1886–2026): ", 1886, 2026);

        builder.setModel(model)
                .setEnginePower(enginePower)
                .setYear(year);
    }
}