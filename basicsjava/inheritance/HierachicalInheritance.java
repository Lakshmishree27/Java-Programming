/*
 * Topic         : Hierarchical Inheritance
 * Objective     : Demonstrate Car and Bike inheriting from Vehicle and overriding start().
 * Sample Output :
 * it opens roofs and play music
 * It will on all Indicators
 */
package oops.inheritance;

class Vehicle {
    void start() {
        System.out.println("it will start");
    }

    void stop() {
        System.out.println("it will stop");
    }

    void display() {
        System.out.println("Details of vehicle");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("it opens roofs and play music");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("It will on all Indicators");
    }
}

public class HierachicalInheritance {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        Bike bike = new Bike();
        bike.start();
    }
}
