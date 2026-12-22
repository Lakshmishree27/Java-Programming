class Base {
    String color = "White";

    void display() {
        System.out.println("Base display method.");
    }
}

class Derived extends Base {
    String color = "Black";

    void printColors() {
        System.out.println("Child color: " + color);
        System.out.println("Parent color: " + super.color);
        super.display();
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Derived d = new Derived();
        d.printColors();
    }
}
