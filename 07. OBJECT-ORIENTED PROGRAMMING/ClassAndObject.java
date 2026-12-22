public class ClassAndObject {
    String brand;
    int speed;

    void display() {
        System.out.println("Brand: " + brand + ", Speed: " + speed + " km/h");
    }

    public static void main(String[] args) {
        ClassAndObject car = new ClassAndObject();
        car.brand = "Honda";
        car.speed = 120;
        car.display();
    }
}
