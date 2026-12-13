package app;

public class Main {

    public static void main(String[] args) {

        //ArrayList vs LinkedList
        ListBenchmark.run();

        //List vs HashSet
        System.out.println("---------------------------------------------------");
        SearchBenchmark.run();

        //Comparable, equals() & hashCode()
        System.out.println("---------------------------------------------------");
        SetBenchmark.run();
    }
}