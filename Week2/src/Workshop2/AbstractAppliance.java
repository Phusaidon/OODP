package Workshop2;

abstract class Appliance {
    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {
    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class AbstractAppliance {
    public static void main(String[] args) {
        WashingMachine machine = new WashingMachine();
        machine.turnOn();
        machine.operate();
    }
}