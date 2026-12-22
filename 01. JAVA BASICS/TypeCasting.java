public class TypeCasting {
    public static void main(String[] args) {
        // Widening casting (automatic)
        int num = 10;
        double widened = num;
        System.out.println("Int to double: " + widened);

        // Narrowing casting (manual)
        double value = 9.78;
        int narrowed = (int) value;
        System.out.println("Double to int: " + narrowed);
    }
}
