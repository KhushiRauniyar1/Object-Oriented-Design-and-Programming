
package week2;

interface Readable1 {
    void read();
}

interface Writable1 {
    void write();
}

class Book1 implements Readable1, Writable1 {

    public void read() {
        System.out.println("Reading a book.");
    }

    public void write() {
        System.out.println("Writing a book.");
    }
}

public class question11 {
    public static void main(String[] args) {

        Book1 b = new Book1();

        b.read();
        b.write();

    }
}
