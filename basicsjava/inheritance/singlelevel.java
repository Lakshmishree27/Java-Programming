/*
 * Topic         : Single-Level Inheritance
 * Objective     : Demonstrate single-level inheritance where Dog extends Animal.
 * Sample Output :
 * Animal is eating
 * Dog is barking
 */
package inheritance;

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class singlelevel {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }
}
