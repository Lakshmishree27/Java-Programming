/*
 * Topic         : Method Overloading
 * Objective     : Demonstrate overloading add() with different numbers of parameters.
 * Sample Output :
 * 10
 */

public class Calculator {

    // Example for method overloading
    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    void add(int a, int b, int c, int d) {
        System.out.println(a + b + c + d);
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.add(2, 8);
    }
}
