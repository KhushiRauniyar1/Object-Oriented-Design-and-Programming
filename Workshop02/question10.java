
package week2;

interface Swimable1 {
    void swim();
}

interface Flyable1 {
    void fly();
}

class Duck1 implements Swimable1, Flyable1 {

    public void swim() {
        System.out.println("Duck can swim.");
    }

    public void fly() {
        System.out.println("Duck can fly.");
    }
}

public class question10 {
    public static void main(String[] args) {

        Duck1 d = new Duck1();

        d.swim();
        d.fly();

    }
}
