
package week2;

abstract class Appliance1 {

    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class WashingMachine1 extends Appliance1 {

    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class question8 {
    public static void main(String[] args) {

        WashingMachine1 w = new WashingMachine1();

        w.turnOn();
        w.operate();

    }
}
