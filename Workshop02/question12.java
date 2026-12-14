
package week2;

interface A1 {

    default void show() {
        System.out.println("This is interface A.");
    }
}

interface B1 {

    default void show() {
        System.out.println("This is interface B.");
    }
}

class C1 implements A1, B1 {

    public void show() {
        A1.super.show();
        B1.super.show();

        System.out.println("Conflict resolved.");
    }
}

public class question12 {
    public static void main(String[] args) {

        C1 obj = new C1();

        obj.show();

    }
}
