
class Dog {

    void speak() {
        System.out.println("Dog is barking");
    }

    void run() {
        System.out.println("Dog is running");
    }

    void eat() {
        System.out.println("Dog is eating");
    }
}

public class Itpr {
    public static void main(String[] args) {

        Dog d1 = new Dog();

        d1.speak();
        d1.run();
        d1.eat();
    }
}
