package model.product;

import java.util.Comparator;
import java.util.Objects;

public class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("Название: %-15s | Цена: %8.2f | Кол-во: %d",
                name, price, quantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (getClass() != o.getClass()) return false;
        Product other = (Product) o;
        return
                Objects.equals(name, other.name) &&
                        quantity == other.quantity &&
                        price == other.price;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, quantity, price);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public static final Comparator<Product> BY_NAME =
            (left, right) -> left.getName().compareTo(right.getName());

    public static final Comparator<Product> BY_PRICE =
            (left, right) -> Double.compare(left.getPrice(), right.getPrice());

    public static final Comparator<Product> BY_QUANTITY =
            (left, right) -> Integer.compare(left.getQuantity(), right.getQuantity());

    public static final Comparator<Product> DEFAULT_SORT = (left, right) -> {
        int result = BY_NAME.compare(left, right);
        if (result != 0) {
            return result;
        }
        result = BY_PRICE.compare(left, right);
        if (result != 0) {
            return result;
        }
        return BY_QUANTITY.compare(left, right);
    };
}
