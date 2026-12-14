
package week2;

interface Runnable1 {
    void run();
}

class Car1 implements Runnable1 {

    public void run() {
        System.out.println("Car is running.");
    }
}

public class question9 {
    public static void main(String[] args) {

        Car1 c = new Car1();

        c.run();

    }
}
