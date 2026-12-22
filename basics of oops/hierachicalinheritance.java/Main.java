/*
 * Topic         : Hierarchical Inheritance & Runtime Polymorphism
 * Objective     : Demonstrate upcasting Payment reference to PhonePay and GooglePay.
 * Compile       : javac -d . payment.java phonepay.java googlePay.java Main.java
 * Run           : java oops.inheritance.HierachicalExample.Main
 * Sample Output :
 * Paying amount using PhonePe
 * Paying amount using Google Pay
 */
package oops.inheritance.HierachicalExample;

public class Main {
    public static void main(String[] args) {
        // Upcasting
        Payment payment = new PhonePay();
        payment.pay();

        payment = new GooglePay();
        payment.pay();
    }
}
