//super() vs. this():create parent class A and child class B.B has two constructors:B() calls this(10), and B(int i) calls super().A() prints "A". B(int i) prints "B".
//input: None
//output: the printed messages from the constructor chain.


class A {
    A() {
        System.out.println("A");
    }
}
public class B extends A {
    B() {
        this(10);   // Calls B(int i)
    }
    B(int i) {
        super();    // Calls parent constructor A()
        System.out.println("B");
    }
    public static void main(String[] args) {
        B obj = new B();
    }
}