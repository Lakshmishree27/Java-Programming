public class FinallyExample {
    public static void main(String[] args) {
        try {
            int num = 25 / 5;
            System.out.println("Result: " + num);
        } catch (ArithmeticException e) {
            System.out.println("Error occurred.");
        } finally {
            System.out.println("Finally block always executes.");
        }
    }
}
