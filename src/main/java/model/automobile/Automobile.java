package model.automobile;

import java.util.Comparator;
import java.util.Objects;

public class Automobile {
    private String model;
    private double enginePower;
    private int year;

    public Automobile(String model, double enginePower, int year) {
        this.model = model;
        this.enginePower = enginePower;
        this.year = year;
    }

    @Override
    public String toString() {
        return String.format("Модель: %-20s | Мощность: %6.1f л.с. | Год: %d",
                model, enginePower, year);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (getClass() != o.getClass()) return false;
        Automobile other = (Automobile) o;
        return
                Objects.equals(model, other.model) &&
                year == other.year &&
                enginePower == other.enginePower;
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, year, enginePower);
    }

    public String getModel() {
        return model;
    }

    public double getEnginePower() {
        return enginePower;
    }

    public int getYear() {
        return year;
    }

    public static final Comparator<Automobile> BY_MODEL =
            (left, right) -> left.getModel().compareTo(right.getModel());

    public static final Comparator<Automobile> BY_YEAR =
            (left, right) -> Integer.compare(left.getYear(), right.getYear());

    public static final Comparator<Automobile> BY_POWER =
            (left, right) -> Double.compare(left.getEnginePower(), right.getEnginePower());

    public static final Comparator<Automobile> DEFAULT_SORT = (left, right) -> {
        int result = BY_MODEL.compare(left, right);
        if (result != 0) {
            return result;
        }
        result = BY_YEAR.compare(left, right);
        if (result != 0) {
            return result;
        }
        return BY_POWER.compare(left, right);
    };
}
