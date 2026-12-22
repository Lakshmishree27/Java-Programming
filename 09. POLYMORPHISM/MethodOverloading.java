public class MethodOverloading {
    int multiply(int a, int b) {
        return a * b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    public static void main(String[] args) {
        MethodOverloading calc = new MethodOverloading();
        System.out.println("Product of 2 numbers: " + calc.multiply(3, 4));
        System.out.println("Product of 3 numbers: " + calc.multiply(3, 4, 5));
    }
}
