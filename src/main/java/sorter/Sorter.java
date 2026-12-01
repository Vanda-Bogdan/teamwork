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
        //selectionSort(list, comparator);
        mergeSort(list, comparator);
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

        mergeSort(evenItems, comparator);

        for (int k = 0; k < evenPositions.size(); k++) {
            list.set(evenPositions.get(k), evenItems.get(k));
        }
    }

    @Deprecated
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

    @Deprecated
    private static <T> void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }


    private static <T> void mergeSort(List<T> list, Comparator<T> comparator) {
        if (list.size() < 2) {
            return;
        }
        List<T> buffer = new ArrayList<>(list);
        mergeSort(list, buffer, 0, list.size(), comparator);
    }

    private static <T> void mergeSort(List<T> list, List<T> buffer, int from, int to, Comparator<T> comparator) {
        if (to - from < 2) {
            return;
        }
        int mid = (from + to) >>> 1;
        mergeSort(list, buffer, from, mid, comparator);
        mergeSort(list, buffer, mid, to, comparator);
        merge(list, buffer, from, mid, to, comparator);
    }

    private static <T> void merge(List<T> list, List<T> buffer, int from, int mid, int to, Comparator<T> comparator) {
        for (int i = from; i < to; i++) {
            buffer.set(i, list.get(i));
        }
        int i = from, j = mid, k = from;
        while (i < mid && j < to) {
            if (comparator.compare(buffer.get(i), buffer.get(j)) <= 0) {
                list.set(k++, buffer.get(i++));
            } else {
                list.set(k++, buffer.get(j++));
            }
        }
        while (i < mid) {
            list.set(k++, buffer.get(i++));
        }
    }
}