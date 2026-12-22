/*
 * Topic         : Encapsulation
 * Objective     : Create a Bank object, view balance, deposit money, and view updated balance.
 * Sample Output :
 * Balance is = 2000
 * Balance is = 5000
 */
package oops.encapsulation;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        // bank.atm();
        bank.phonepay();

        bank.setDeposite(3000);
        bank.atm();
    }
}
