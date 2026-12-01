package sorter;

import java.util.Comparator;
import java.util.List;

public record SortChoice<T>(
        Comparator<T> comparator,
        boolean onlyEvenValues,
        IsEvenCheck<T> isEvenCheck
) {

    public static <T> SortChoice<T> normal(Comparator<T> comparator) {
        return new SortChoice<>(comparator, false, null);
    }

    public static <T> SortChoice<T> onlyEven(Comparator<T> comparator, IsEvenCheck<T> isEvenCheck) {
        return new SortChoice<>(comparator, true, isEvenCheck);
    }

    public void applyTo(List<T> list) {
        if (onlyEvenValues) {
            Sorter.sortOnlyEvenValues(list, comparator, isEvenCheck);
        } else {
            Sorter.sort(list, comparator);
        }
    }
}