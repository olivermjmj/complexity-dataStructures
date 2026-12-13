package app;

import java.util.*;

public class SetBenchmark {

    private static final int size = 500_000;
    private static final int repetitions = 10_000;
    private static final int measurementRuns = 5;

    //------------------------------------------------------------------------------------------------------------------

    private static volatile int sink;

    public static void run() {

        Set<Person> treeSet = new TreeSet<>();
        Set<Person> hashSet = new HashSet<>();

        demonstrate(treeSet);
        demonstrate(hashSet);

        benchmark(treeSet);
        benchmark(hashSet);
    }

    //------------------------------------------------------------------------------------------------------------------

    public static void demonstrate(Set<Person> set) {

        Person person = new Person(1, "Oliver");
        Person search = new Person(1, "Oliver");

        System.out.println(set.getClass().getSimpleName());

        System.out.println("Add: " + set.add(person));
        System.out.println("Contains: " + set.contains(search));
        System.out.println("Remove: " + set.remove(search));

        System.out.println();
    }

    //------------------------------------------------------------------------------------------------------------------

    public static void benchmark(Set<Person> set) {

        for (int i = 0; i < size; i++) {
            set.add(new Person(i, "Person " + i));
        }

        List<Person> testPersons = new ArrayList<>();

        for (int i = 0; i < repetitions; i++) {
            testPersons.add(new Person(size + i, "Test " + i));
        }

        long totalAdd = 0;
        long totalContains = 0;
        long totalRemove = 0;

        // First iteration is warm-up
        for (int i = 0; i <= measurementRuns; i++) {

            long start = System.nanoTime();

            for (Person person : testPersons) {
                set.add(person);
            }

            long addTime = System.nanoTime() - start;

            int found = 0;

            start = System.nanoTime();

            for (Person person : testPersons) {
                if (set.contains(person)) {
                    found++;
                }
            }

            long containsTime = System.nanoTime() - start;

            sink = found;

            start = System.nanoTime();

            for (Person person : testPersons) {
                set.remove(person);
            }

            long removeTime = System.nanoTime() - start;

            // Ignore warm-up
            if (i > 0) {
                totalAdd += addTime;
                totalContains += containsTime;
                totalRemove += removeTime;
            }
        }

        long operations = (long) measurementRuns * repetitions;

        System.out.println(set.getClass().getSimpleName());

        System.out.println("Average ADD: " + totalAdd / operations + " ns");

        System.out.println("Average CONTAINS: " + totalContains / operations + " ns");

        System.out.println("Average REMOVE: " + totalRemove / operations + " ns");

        System.out.println();
    }
}