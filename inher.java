import java.util.Scanner;
class Laptop {   // removed final
    final int amount = 50_000;
    String name = "ASUS";
    void display() {   // removed final
        System.out.println(name);
        System.out.println(amount);
    }
}
class Asus extends Laptop { }
class Processor extends Asus {
    int amount = 75_000;
    String name = "HP";
    @Override
    void display() {
        System.out.println(name);
        System.out.println(amount);
    }
}
class Basic {
    public static void main(String[] args) {
        Processor ob = new Processor();   // removed final
        ob.display();
    }
}