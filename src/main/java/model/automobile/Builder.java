package model.automobile;

public interface Builder {
    Builder setModel(String model);
    Builder setEnginePower(double enginePower);
    Builder setYear(int year);
    void reset();
}
