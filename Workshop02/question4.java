
package week2;

interface Flyable {
    void fly();
}

class Animal1 {
    void eat() {
        System.out.println("Animal eats food.");
    }
}

class Eagle1 extends Animal1 implements Flyable {
    public void fly() {
        System.out.println("Eagle can fly.");
    }
}

public class question4 {
    public static void main(String[] args) {

        Eagle1 e = new Eagle1();

        e.eat();
        e.fly();

    }
}
