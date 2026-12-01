package sorter;

@FunctionalInterface
public interface IsEvenCheck<T> {
    boolean isEven(T item);
}