package sorter;


import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public class Sorter {
    public static <T> void sort(List<T> list, Comparator<T> comparator) {
        if (list == null || list.isEmpty()) {
            return;
        }
        list.sort(comparator);
    }

    public static <T> void sortEvenOnly(List<T> list, Comparator<T> comparator, Function<T, Number> fieldExtractor) {
        if (list == null || list.size() < 2) return;

        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            T current = list.get(i);
            long currentVal = fieldExtractor.apply(current).longValue();


            if (currentVal % 2 != 0) {
                continue;
            }


            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                T next = list.get(j);
                long nextVal = fieldExtractor.apply(next).longValue();


                if (nextVal % 2 == 0) {
                    if (comparator.compare(list.get(minIndex), next) > 0) {
                        minIndex = j;
                    }
                }
            }


            if (minIndex != i) {
                T temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }

}
