
package week2;

class Vehicle2 {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car2 extends Vehicle2 {
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class question6 {
    public static void main(String[] args) {

        Car2 c = new Car2();

        c.start();

    }
}
