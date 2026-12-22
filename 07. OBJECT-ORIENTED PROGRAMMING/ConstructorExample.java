public class ConstructorExample {
    String message;

    ConstructorExample() {
        message = "Default constructor called!";
    }

    public static void main(String[] args) {
        ConstructorExample obj = new ConstructorExample();
        System.out.println(obj.message);
    }
}
