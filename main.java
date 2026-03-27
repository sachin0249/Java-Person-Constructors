class Person {
    String name;
    int age;

    // Default Constructor
    Person() {
        name = "Unknown";
        age = 0;
    }

    // Parameterized Constructor
    Person(String n, int a) {
        name = n;
        age = a;
    }

    // Copy Constructor
    Person(Person p) {
        name = p.name;
        age = p.age;
    }

    // Display method
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {

        // Using Default Constructor
        Person p1 = new Person();

        // Using Parameterized Constructor
        Person p2 = new Person("Sachin", 20);

        // Using Copy Constructor
        Person p3 = new Person(p2);

        // Display all
        p1.display();
        p2.display();
        p3.display();
    }
}
