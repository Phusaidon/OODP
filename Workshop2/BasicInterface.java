package Workshop2;

interface Runnable1 {
    void run();
}

class Car1 implements Runnable1 {
    public void run() {
        System.out.println("Car is running.");
    }
}

public class BasicInterface {
    public static void main(String[] args) {
        Car1 car = new Car1();
        car.run();
    }
}