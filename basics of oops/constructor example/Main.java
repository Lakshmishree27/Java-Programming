/*
 * Topic         : Constructors
 * Objective     : Demonstrate parameterized and non-parameterized constructors.
 * Sample Output :
 * 2
 * Rahul
 * 3
 * Rashmi
 * 4
 * Varsha
 */
package constructorExamples;

// Constructor - parameterized and non-parameterized constructors

class Employee {
    int id = 1;
    String name = "abc";

    Employee() {
        System.out.println("Hello");
    }

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee(2, "Rahul");
        System.out.println(emp.id);
        System.out.println(emp.name);

        Employee emp2 = new Employee(3, "Rashmi");
        System.out.println(emp2.id);
        System.out.println(emp2.name);

        Employee emp3 = new Employee(4, "Varsha");
        System.out.println(emp3.id);
        System.out.println(emp3.name);
    }
}
