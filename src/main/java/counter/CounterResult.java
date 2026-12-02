package counter;

public class CounterResult {

    private final long count;
    private final String element;

    public long getCount() {
        return count;
    }

    public String getElement() {
        return element;
    }

    public CounterResult(long count, String element) {
        this.count = count;
        this.element = element;
    }

    public CounterResult() {
        this.count = 0;
        this.element = "";
    }
}
