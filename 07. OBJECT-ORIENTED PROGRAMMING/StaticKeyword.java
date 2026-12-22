public class StaticKeyword {
    static int count = 0;

    StaticKeyword() {
        count++;
    }

    static void showCount() {
        System.out.println("Total objects created: " + count);
    }

    public static void main(String[] args) {
        new StaticKeyword();
        new StaticKeyword();
        new StaticKeyword();
        showCount();
    }
}
