package module2;

/*
 * Generalization and Specialization in Java:
 *
 * Generalization = creating a common parent class for shared features
 * Specialization = creating child classes with specific features
 *
 * Example used here: Home Appliances
 * Appliance -> WashingMachine, Microwave
 */

// Generalized parent class
class Appliance {
    void turnOn() {
        System.out.println("Appliance is turned ON");
    }

    void turnOff() {
        System.out.println("Appliance is turned OFF");
    }
}

// Specialized child class 1
class WashingMachine extends Appliance {
    void washClothes() {
        System.out.println("Washing clothes");
    }
}

// Specialized child class 2
class Microwave extends Appliance {
    void heatFood() {
        System.out.println("Heating food");
    }
}

public class GeneralizationSpecialization {
    public static void main(String[] args) {

        // WashingMachine object
        WashingMachine wm = new WashingMachine();
        wm.turnOn();
        wm.washClothes();
        wm.turnOff();

        System.out.println();

        // Microwave object
        Microwave mw = new Microwave();
        mw.turnOn();
        mw.heatFood();
        mw.turnOff();
    }
}