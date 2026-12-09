package Workshop2;

class Animal5 {
    Animal5() {
        System.out.println("Animal created");
    }
}

class Dog5 extends Animal5 {
    Dog5() {
        super();
        System.out.println("Dog created");
    }
}

public class SuperConstructor {
    public static void main(String[] args) {
        Dog5 dog = new Dog5();
    }
}