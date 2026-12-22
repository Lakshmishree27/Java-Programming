import java.lang.reflect.Method;

public class ReflectionExample {
    public void sayHello() {
        System.out.println("Hello from ReflectionExample!");
    }

    public static void main(String[] args) {
        Class<?> cls = ReflectionExample.class;
        System.out.println("Class name: " + cls.getName());

        System.out.println("Methods:");
        for (Method method : cls.getDeclaredMethods()) {
            System.out.println("- " + method.getName());
        }
    }
}
