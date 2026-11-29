package iterator;

import java.util.Iterator;

public class FibonacciSequence implements Sequence {

    private final int limit;

    public FibonacciSequence(int limit) {
        this.limit = limit;
    }

    public FibonacciSequence() {
        this(-1);
    }

    @Override
    public Iterator<Integer> iterator() {
        return new FibonacciIterator(limit);
    }
}