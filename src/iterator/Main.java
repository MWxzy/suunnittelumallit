package iterator;

import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Sequence fib10 = new FibonacciSequence(10);
        Iterator<Integer> it = fib10.iterator();
        System.out.print("First 10 Fibonacci numbers: ");
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        Sequence infiniteFib = new FibonacciSequence();   // no limit
        Iterator<Integer> infIt = infiniteFib.iterator();
        System.out.print("First 5 of the infinite sequence: ");
        for (int i = 0; i < 5 && infIt.hasNext(); i++) {
            System.out.print(infIt.next() + " ");
        }
        System.out.println();

        Sequence sharedSeq = new FibonacciSequence(5);
        Iterator<Integer> it1 = sharedSeq.iterator();
        Iterator<Integer> it2 = sharedSeq.iterator();

        System.out.print("Iterator 1: ");
        while (it1.hasNext()) System.out.print(it1.next() + " ");
        System.out.println();

        System.out.print("Iterator 2 (starts from beginning): ");
        while (it2.hasNext()) System.out.print(it2.next() + " ");
        System.out.println();
    }
}