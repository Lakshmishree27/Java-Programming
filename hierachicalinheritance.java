/*
 * Topic         : Inheritance (Hierarchical Inheritance)
 * Objective     : Demonstrate hierarchical inheritance where Car and Bike
 *                 both extend the common parent class Vehicle.
 * Sample Output :
 * Vehicle is starting
 * Car is driving
 * Vehicle is starting
 * Bike is riding
 */

class BaseVehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class MyCar extends BaseVehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}

class MyBike extends BaseVehicle {
    void ride() {
        System.out.println("Bike is riding");
    }
}

public class hierachicalinheritance {
    public static void main(String[] args) {
        MyCar car = new MyCar();
        car.start();
        car.drive();

        MyBike bike = new MyBike();
        bike.start();
        bike.ride();
    }
}
