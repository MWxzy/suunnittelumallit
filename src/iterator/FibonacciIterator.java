package iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class FibonacciIterator implements Iterator<Integer> {

    private final int limit;
    private int count = 0;
    private long current = 1;
    private long next    = 1;

    public FibonacciIterator(int limit) {
        this.limit = limit;
    }

    @Override
    public boolean hasNext() {
        return limit < 0 || count < limit;
    }

    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int result = (int) current;
        long newNext = current + next;
        current = next;
        next    = newNext;
        count++;
        return result;
    }
}