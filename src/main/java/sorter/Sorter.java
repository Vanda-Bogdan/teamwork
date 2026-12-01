package sorter;


import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public class Sorter {
    public static <T> void sort(List<T> list, Comparator<T> comparator) {
        if (list == null || list.isEmpty()) {
            return;
        }
        list.sort(comparator);
    }

    public static <T> void sortEvenOnly(List<T> list, Comparator<T> comparator, ToIntFunction<T> fieldExtractor) {
        if (list == null || list.size() < 2) return;

        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                T current = list.get(j);
                T next = list.get(j + 1);

                int currentVal = fieldExtractor.applyAsInt(current);
                int nextVal = fieldExtractor.applyAsInt(next);

                if (currentVal % 2 == 0 && nextVal % 2 == 0) {
                    if (comparator.compare(current, next) > 0) {
                        list.set(j, next);
                        list.set(j + 1, current);
                    }
                }
            }
        }
    }

}
