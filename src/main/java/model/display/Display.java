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

    //уберу реализацию интерфейса Comparable таким способом
    /*@Override
    public int compareTo(Display other) {
        return Comparator.comparing(Display::getModel)
                .thenComparingDouble(Display::getDiagonal)
                .thenComparingInt(Display::getRefreshRate)
                .compare(this, other);
    }*/

    public static final Comparator<Display> BY_MODEL =
            Comparator.comparing(Display::getModel);

    public static final Comparator<Display> BY_DIAGONAL =
            Comparator.comparingDouble(Display::getDiagonal);

    public static final Comparator<Display> BY_REFRESH_RATE =
            Comparator.comparingInt(Display::getRefreshRate);


    public static final Comparator<Display> DEFAULT_SORT =
            BY_MODEL
                    .thenComparing(BY_DIAGONAL)
                    .thenComparing(BY_REFRESH_RATE);
}
