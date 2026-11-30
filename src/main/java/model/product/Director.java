package model.product;

public class Director {
    public void constructTest1(Builder builder) {
        builder.reset();
        builder.setName("Dr. Papper");
        builder.setPrice(90.0);
        builder.setQuantity(10);
    }

    public void constructTest2(Builder builder) {
        builder.reset();
        builder.setName("Coca-cola");
        builder.setPrice(78.0);
        builder.setQuantity(5);
    }

    public void constructTest3(Builder builder) {
        builder.reset();
        builder.setName("Coffee");
        builder.setPrice(799.99);
        builder.setQuantity(1);
    }
}
