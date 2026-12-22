/*
 * Topic         : Encapsulation
 * Objective     : Protect account balance using a private field and expose
 *                 controlled access through methods.
 * Note          : Fixed logical mistake in setDeposite() to add the deposit
 *                 amount (when positive) instead of overwriting the balance.
 */
package oops.encapsulation;

public class Bank {
    private int balance = 2000;

    public void atm() {
        System.out.println("Balance is = " + balance);
    }

    public void phonepay() {
        System.out.println("Balance is = " + balance);
    }

    public void setDeposite(int amount) {
        if (amount > 0) {
            this.balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
}
