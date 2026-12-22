public class InnerClass {
    private String message = "Hello from Outer class!";

    class Inner {
        void display() {
            System.out.println(message);
        }
    }

    public static void main(String[] args) {
        InnerClass outer = new InnerClass();
        InnerClass.Inner inner = outer.new Inner();
        inner.display();
    }
}
