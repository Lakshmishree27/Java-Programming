/*
 * Topic         : Hierarchical Inheritance
 * Objective     : Subclass GooglePay overriding Payment.pay().
 * Note          : Fixed invalid package name containing spaces and class implementation.
 */
package oops.inheritance.HierachicalExample;

class GooglePay extends Payment {
    @Override
    void pay() {
        System.out.println("Paying amount using Google Pay");
    }
}
