package app;

import java.util.*;

public class SearchBenchmark {

    private static final int size = 500_000;
    private static final int measurementRuns = 5;
    private static volatile boolean sink;

    public static void run() {

        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> hashSet = new HashSet<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }

        benchmark(arrayList);
        benchmark(hashSet);
    }

    //------------------------------------------------------------------------------------------------------------------

    public static void benchmark(Collection<Integer> collection) {

        System.out.println(collection.getClass().getSimpleName());

        System.out.println("Average FIRST: " + measureContains(collection, 0) + " ns");

        System.out.println("Average LAST: " + measureContains(collection, size - 1) + " ns");

        System.out.println("Average NOT FOUND: " + measureContains(collection, -1) + " ns");

        System.out.println();
    }

    //------------------------------------------------------------------------------------------------------------------

    public static long measureContains(
            Collection<Integer> collection, int value) {

        long total = 0;

        // Warm-up
        sink = collection.contains(value);

        for (int i = 0; i < measurementRuns; i++) {

            long start = System.nanoTime();

            boolean found = collection.contains(value);

            long end = System.nanoTime();

            sink = found;

            total += end - start;
        }

        return total / measurementRuns;
    }
}
