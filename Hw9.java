package test;

// Parent class
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }

    // Overloaded methods
    void eat() {
        System.out.println("Animal eats food");
    }

    void eat(String foodType) {
        System.out.println("Animal eats " + foodType);
    }
}

// Child class (Overriding)
class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Main class
public class Hw9 {

    public static void main(String[] args) {

        // Method Overloading
        Animal a = new Animal();
        a.eat();
        a.eat("meat");

        System.out.println();

        // Method Overriding
        Animal obj = new Dog();
        obj.sound();
    }
}
