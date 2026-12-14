
package week2;

abstract class Shape1 {
    abstract void area();
}

class Circle1 extends Shape1 {
    void area() {
        int r = 5;
        double result = 3.14 * r * r;

        System.out.println("Circle Area: " + result);
    }
}

class Rectangle1 extends Shape1 {
    void area() {
        int l = 10;
        int b = 5;
        int result = l * b;

        System.out.println("Rectangle Area: " + result);
    }
}

public class question7 {
    public static void main(String[] args) {

        Circle1 c = new Circle1();
        Rectangle1 r = new Rectangle1();

        c.area();
        r.area();

    }
}
