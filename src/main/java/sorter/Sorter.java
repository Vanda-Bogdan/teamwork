package sorter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public final class Sorter {

    private Sorter() {
    }


    public static <T> void sort(List<T> list, Comparator<T> comparator) {
        if (list == null || list.size() < 2) {
            return;
        }
        selectionSort(list, comparator);
    }


    public static <T> void sortOnlyEvenValues(
            List<T> list,
            Comparator<T> comparator,
            IsEvenCheck<T> isEvenCheck) {
        if (list == null || list.size() < 2) {
            return;
        }

        List<Integer> evenPositions = new ArrayList<>();
        List<T> evenItems = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            T item = list.get(i);
            if (isEvenCheck.isEven(item)) {
                evenPositions.add(i);
                evenItems.add(item);
            }
        }

        selectionSort(evenItems, comparator);

        for (int k = 0; k < evenPositions.size(); k++) {
            list.set(evenPositions.get(k), evenItems.get(k));
        }
    }

    private static <T> void selectionSort(List<T> list, Comparator<T> comparator) {
        for (int i = 0; i < list.size() - 1; i++) {
            int indexOfMin = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (comparator.compare(list.get(j), list.get(indexOfMin)) < 0) {
                    indexOfMin = j;
                }
            }
            if (indexOfMin != i) {
                swap(list, i, indexOfMin);
            }
        }
    }

    private static <T> void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}