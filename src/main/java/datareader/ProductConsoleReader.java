package datareader;

import model.product.ProductBuilder;
import validator.InputValidator;

import java.util.Scanner;

public class ProductConsoleReader implements ConsoleReader<ProductBuilder> {

    private final Scanner scanner;

    public ProductConsoleReader(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void readData(ProductBuilder builder) {
        String name = InputValidator.readNonEmptyLine(scanner, "Введите название продукта: ");
        double price = InputValidator.readDouble(scanner, "Введите цену (> 0, до 10 000 000): ", 0.01, 10_000_000.0);
        int quantity = InputValidator.readInt(scanner, "Введите количество (0–1 000 000): ", 0, 1_000_000);

        builder.setName(name)
                .setPrice(price)
                .setQuantity(quantity);
    }
}