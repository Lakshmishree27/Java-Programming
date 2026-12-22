abstract class AbstractAnimal {
    abstract void makeSound();

    void sleep() {
        System.out.println("Animal is sleeping.");
    }
}

class Lion extends AbstractAnimal {
    @Override
    void makeSound() {
        System.out.println("Lion roars.");
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Lion lion = new Lion();
        lion.makeSound();
        lion.sleep();
    }
}
