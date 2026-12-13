package app;

import java.util.*;

public class ListBenchmark {

    private static final int size = 500_000;
    private static final int middle = 250_000;
    private static final int repetitions = 10_000;
    private static final int measurementRuns = 5;

    private static volatile int sink;

    //------------------------------------------------------------------------------------------------------------------

    public static void run() {

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        benchmark(arrayList);
        benchmark(linkedList);
    }

    //------------------------------------------------------------------------------------------------------------------

    public static void benchmark(List<Integer> list) {

        long totalGet = 0;
        long totalAdd = 0;
        long totalRemove = 0;
        long totalAddFirst = 0;

        // Warm-up
        measureGet(list);
        measureAdd(list);
        measureRemove(list);
        measureAddFirst(copyList(list));

        // Measurements
        for (int i = 0; i < measurementRuns; i++) {

            totalGet += measureGet(list);
            totalAdd += measureAdd(list);
            totalRemove += measureRemove(list);
            totalAddFirst += measureAddFirst(copyList(list));
        }

        System.out.println(list.getClass().getSimpleName());

        System.out.println("Average GET: " + totalGet / measurementRuns + " ns");

        System.out.println("Average ADD: " + totalAdd / measurementRuns + " ns");

        System.out.println("Average REMOVE: " + totalRemove / measurementRuns + " ns");

        System.out.println("Average ADD FIRST (10,000 operations): " + totalAddFirst / measurementRuns + " ns");

        System.out.println();
    }

    //------------------------------------------------------------------------------------------------------------------

    public static List<Integer> copyList(List<Integer> list) {

        if (list instanceof ArrayList) {
            return new ArrayList<>(list);
        }

        return new LinkedList<>(list);
    }

    //------------------------------------------------------------------------------------------------------------------

    public static long measureGet(List<Integer> list) {

        long start = System.nanoTime();

        int value = list.get(middle);

        long end = System.nanoTime();

        sink = value;

        return end - start;
    }

    //------------------------------------------------------------------------------------------------------------------

    public static long measureAdd(List<Integer> list) {

        long start = System.nanoTime();

        list.add(middle, 99);

        return System.nanoTime() - start;
    }

    //------------------------------------------------------------------------------------------------------------------

    public static long measureRemove(List<Integer> list) {

        long start = System.nanoTime();

        int value = list.remove(middle);

        long end = System.nanoTime();

        sink = value;

        return end - start;
    }

    //------------------------------------------------------------------------------------------------------------------

    public static long measureAddFirst(List<Integer> list) {

        long start = System.nanoTime();

        for (int i = 0; i < repetitions; i++) {
            list.add(0, 99);
        }

        return System.nanoTime() - start;
    }
}