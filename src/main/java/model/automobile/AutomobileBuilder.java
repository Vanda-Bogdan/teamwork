package model.automobile;

import model.EntityBuilder;

public class AutomobileBuilder implements EntityBuilder<Automobile>, Builder {

    private String model;
    private double enginePower;
    private int year;

    @Override
    public Automobile build() {
        return new Automobile(model, enginePower, year);
    }

    @Override
    public AutomobileBuilder setModel(String model) {
        this.model = model;
        return this;
    }

    @Override
    public AutomobileBuilder setEnginePower(double enginePower) {
        this.enginePower = enginePower;
        return this;
    }

    @Override
    public AutomobileBuilder setYear(int year) {
        this.year = year;
        return this;
    }

    @Override
    public void reset(){
        this.model = "";
        this.enginePower = 0.0;
        this.year = 0;
    }
}
