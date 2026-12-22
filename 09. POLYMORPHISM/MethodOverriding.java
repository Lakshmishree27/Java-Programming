class AnimalSound {
    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Cat extends AnimalSound {
    @Override
    void sound() {
        System.out.println("Cat meows.");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Cat c = new Cat();
        c.sound();
    }
}
