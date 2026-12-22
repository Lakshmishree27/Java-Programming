/*
 * Topic         : Inheritance (Hierarchical Inheritance)
 * Objective     : Demonstrate hierarchical inheritance with a Payment parent class
 *                 and PhonePay and GooglePay child classes.
 * Sample Output :
 * Paying amount using PhonePe
 * Paying amount using Google Pay
 */

class Payment {
    void pay() {
        System.out.println("Paying amount...");
    }
}

class PhonePay extends Payment {
    @Override
    void pay() {
        System.out.println("Paying amount using PhonePe");
    }
}

class GooglePay extends Payment {
    @Override
    void pay() {
        System.out.println("Paying amount using Google Pay");
    }
}

class Main {
    public static void main(String[] args) {
        // Upcasting parent reference to child objects
        Payment pay = new PhonePay();
        pay.pay();

        pay = new GooglePay();
        pay.pay();
    }
}
