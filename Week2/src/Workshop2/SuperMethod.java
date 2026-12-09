package Workshop2;

class Vehicle1 {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car2 extends Vehicle1 {
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class SuperMethod {
    public static void main(String[] args) {
        Car2 car = new Car2();
        car.start();
    }
}