class GrandParent {
    void showGrandParent() {
        System.out.println("GrandParent class.");
    }
}

class Parent extends GrandParent {
    void showParent() {
        System.out.println("Parent class.");
    }
}

class Child extends Parent {
    void showChild() {
        System.out.println("Child class.");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Child c = new Child();
        c.showGrandParent();
        c.showParent();
        c.showChild();
    }
}
