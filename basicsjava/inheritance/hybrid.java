/*
 * Topic         : Hybrid Inheritance (using Interfaces)
 * Objective     : Demonstrate hybrid inheritance in Java using class inheritance
 *                 combined with multiple interfaces.
 * Sample Output :
 * Device is powered on
 * Printing document...
 * Scanning document...
 */
package inheritance;

class Device {
    void powerOn() {
        System.out.println("Device is powered on");
    }
}

interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class SmartPrinter extends Device implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("Printing document...");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document...");
    }
}

public class hybrid {
    public static void main(String[] args) {
        SmartPrinter printer = new SmartPrinter();
        printer.powerOn();
        printer.print();
        printer.scan();
    }
}
