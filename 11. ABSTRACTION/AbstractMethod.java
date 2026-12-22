abstract class AbstractShape {
    abstract void draw();
}

class Rectangle extends AbstractShape {
    @Override
    void draw() {
        System.out.println("Drawing a rectangle.");
    }
}

public class AbstractMethod {
    public static void main(String[] args) {
        AbstractShape s = new Rectangle();
        s.draw();
    }
}
