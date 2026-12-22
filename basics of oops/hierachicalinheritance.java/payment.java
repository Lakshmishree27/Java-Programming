/*
 * Topic         : Hierarchical Inheritance
 * Objective     : Parent class Payment extended by PhonePay and GooglePay.
 * Note          : Fixed wrong class definition (previously contained GooglePay).
 */
package oops.inheritance.HierachicalExample;

class Payment {
    void pay() {
        System.out.println("Paying amount...");
    }
}
