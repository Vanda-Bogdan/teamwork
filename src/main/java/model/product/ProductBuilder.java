package model.product;

import model.EntityBuilder;
import model.display.Display;

public class ProductBuilder implements EntityBuilder<Product>, Builder  {

    private String name;
    private double price;
    private int quantity;

    @Override
    public Product build() {
        return new Product(name, price, quantity);
    }

    @Override
    public ProductBuilder setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public ProductBuilder setPrice(double price) {
        this.price = price;
        return this;
    }

    @Override
    public ProductBuilder setQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    @Override
    public void reset(){
        this.name = "";
        this.price = 0.0;
        this.quantity = 0;
    }
}
