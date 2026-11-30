package model.automobile;


public class Director {
    public void constructTest1(Builder builder) {
        builder.reset();
        builder.setEnginePower(60.5);
        builder.setModel("Honda Civic");
        builder.setYear(1980);
    }

    public void constructTest2(Builder builder) {
        builder.reset();
        builder.setEnginePower(100.5);
        builder.setModel("Mazda 6");
        builder.setYear(2000);
    }

    public void constructTest3(Builder builder) {
        builder.reset();
        builder.setEnginePower(120.5);
        builder.setModel("Porsche 911");
        builder.setYear(2010);
    }
}
