public class ThisKeyword {
    int id;
    String name;

    ThisKeyword(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void show() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    public static void main(String[] args) {
        ThisKeyword obj = new ThisKeyword(101, "Karan");
        obj.show();
    }
}
