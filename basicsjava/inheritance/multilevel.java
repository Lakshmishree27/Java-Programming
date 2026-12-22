/*
 * Topic         : Multilevel Inheritance
 * Objective     : Demonstrate multilevel inheritance (GrandParent -> Parent -> Child).
 * Sample Output :
 * GrandParent property
 * Parent property
 * Child property
 */
package inheritance;

class GrandParent {
    void grandParentFeature() {
        System.out.println("GrandParent property");
    }
}

class Parent extends GrandParent {
    void parentFeature() {
        System.out.println("Parent property");
    }
}

class Child extends Parent {
    void childFeature() {
        System.out.println("Child property");
    }
}

public class multilevel {
    public static void main(String[] args) {
        Child child = new Child();
        child.grandParentFeature();
        child.parentFeature();
        child.childFeature();
    }
}
