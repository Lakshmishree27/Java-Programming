public class WrapperClass {
    public static void main(String[] args) {
        int a = 10;
        Integer obj = Integer.valueOf(a); // Boxing
        int b = obj.intValue();           // Unboxing

        System.out.println("Primitive: " + a);
        System.out.println("Wrapper object: " + obj);
        System.out.println("Unboxed value: " + b);
    }
}
