import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        students.put(1, "Amit");
        students.put(2, "Neha");
        students.put(3, "Rohan");

        System.out.println("Students map: " + students);
        System.out.println("Roll 2: " + students.get(2));
    }
}
