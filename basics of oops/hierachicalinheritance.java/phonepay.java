/*
 * Topic         : Hierarchical Inheritance
 * Objective     : Subclass PhonePay overriding Payment.pay().
 * Note          : Declared package-private to match lowercase filename phonepay.java.
 */
package oops.inheritance.HierachicalExample;

class PhonePay extends Payment {
    @Override
    void pay() {
        System.out.println("Paying amount using PhonePe");
    }
}
