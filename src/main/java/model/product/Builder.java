package model.product;

public interface Builder {
    Builder setName(String name);
    Builder setPrice(double price);
    Builder setQuantity(int quantity);
    void reset();
}
