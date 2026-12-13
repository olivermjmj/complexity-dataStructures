package app;

public class Person implements Comparable<Person> {

    private final int id;
    private final String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    //------------------------------------------------------------------------------------------------------------------

    @Override
    public int compareTo(Person other) {
        return Integer.compare(this.id, other.id);
    }

    //------------------------------------------------------------------------------------------------------------------

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Person)) {
            return false;
        }

        Person other = (Person) obj;

        return this.id == other.id;
    }

    //------------------------------------------------------------------------------------------------------------------

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}