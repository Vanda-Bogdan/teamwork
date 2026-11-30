package datareader;

import model.product.ProductBuilder;

import java.util.Scanner;

public class ProductConsoleReader implements ConsoleReader<ProductBuilder> {

    private final Scanner scanner;

    public ProductConsoleReader(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void readData(ProductBuilder builder) {
        System.out.print("Введите название продукта: ");
        String name = scanner.nextLine();

        System.out.print("Введите цену: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Введите количество: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        InputValidator.validateProduct(name, price, quantity);
        builder.setName(name)
                .setPrice(price)
                .setQuantity(quantity);
    }
}