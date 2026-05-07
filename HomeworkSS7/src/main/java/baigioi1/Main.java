package baigioi1;

public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog();
        Cat cat1 = new Cat();

        dog1.name = "Ben";
        dog1.age = 7;
        dog1.color = "brown";

        cat1.name = "Cindy";
        cat1.age = 5;
        cat1.breed = "White cat";

        System.out.println("Cat:");
        System.out.println(cat1.name);
        System.out.println(cat1.age);
        System.out.println(cat1.breed);
        cat1.meow();

        System.out.println("\nDog:");
        System.out.println(dog1.name);
        System.out.println(dog1.age);
        System.out.println(dog1.color);
        dog1.bark();

    }
}
