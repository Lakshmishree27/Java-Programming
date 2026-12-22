class Bank {
    int getInterestRate() {
        return 0;
    }
}

class SBI extends Bank {
    @Override
    int getInterestRate() {
        return 6;
    }
}

class HDFC extends Bank {
    @Override
    int getInterestRate() {
        return 7;
    }
}

public class RuntimePolymorphism {
    public static void main(String[] args) {
        Bank b;

        b = new SBI();
        System.out.println("SBI Interest Rate: " + b.getInterestRate() + "%");

        b = new HDFC();
        System.out.println("HDFC Interest Rate: " + b.getInterestRate() + "%");
    }
}
