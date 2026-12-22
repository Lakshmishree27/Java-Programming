/*
 * Topic         : Classes and Objects
 * Objective     : Demonstrate creating a simple class and instantiating objects in Java.
 * Note          : Filename contains spaces, so the class is declared package-private.
 * Sample Output :
 * Student Name: Rahul
 * Student Age : 20
 */

class StudentInfo {
    String name;
    int age;

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age : " + age);
    }
}

class ClassAndObjectsDemo {
    public static void main(String[] args) {
        StudentInfo student = new StudentInfo();
        student.name = "Rahul";
        student.age = 20;
        student.display();
    }
}
