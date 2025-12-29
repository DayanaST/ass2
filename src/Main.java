import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Employee("John", "Lennon", "Manager", 30500));
        people.add(new Employee("George", "Harrison", "Developer", 50000));
        people.add(new Student("Ringo", "Starr", 2.4));
        people.add(new Student("Paul", "McCartney", 3.5));

        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> list) {
        for (Person p : list) {
            System.out.printf("%s earns %.2f tenge\n", p.toString(), p.getPaymentAmount());
        }
    }
}