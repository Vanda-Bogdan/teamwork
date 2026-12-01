package model.display;

import java.util.Comparator;
import java.util.Objects;

public class Display {
    private String model;
    private double diagonal;
    private int refreshRate;

    public Display(String model, double diagonal, int refreshRate) {
        this.model = model;
        this.diagonal = diagonal;
        this.refreshRate = refreshRate;
    }

    @Override
    public String toString() {
        return String.format("Модель: %-15s | Диагональ: %.1f | Частота: %d Гц",
                model, diagonal, refreshRate);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (getClass() != o.getClass()) return false;
        Display other = (Display) o;
        return
                Objects.equals(model, other.model) &&
                        refreshRate == other.refreshRate &&
                        diagonal == other.diagonal;
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, refreshRate, diagonal);
    }

    public String getModel() {
        return model;
    }

    public double getDiagonal() {
        return diagonal;
    }

    public int getRefreshRate() {
        return refreshRate;
    }

    public static final Comparator<Display> BY_MODEL =
            (left, right) -> left.getModel().compareTo(right.getModel());

    public static final Comparator<Display> BY_DIAGONAL =
            (left, right) -> Double.compare(left.getDiagonal(), right.getDiagonal());

    public static final Comparator<Display> BY_REFRESH_RATE =
            (left, right) -> Integer.compare(left.getRefreshRate(), right.getRefreshRate());

    public static final Comparator<Display> DEFAULT_SORT = (left, right) -> {
        int result = BY_MODEL.compare(left, right);
        if (result != 0) {
            return result;
        }
        result = BY_DIAGONAL.compare(left, right);
        if (result != 0) {
            return result;
        }
        return BY_REFRESH_RATE.compare(left, right);
    };
}
