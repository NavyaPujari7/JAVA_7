//create a class A with method(int i).create a class B that extends A. in B, add method(double d) (overloading) and @override method(int i) (overriding).expalin the difference.
//input: none
//output: explanation of the concepts.


class A {
    void method(int i) {
        System.out.println("Class A - method with int: " + i);
    }
}
class B extends A {
    void method(double d) {
        System.out.println("Class B - method with double: " + d);
    }
    @Override
    void method(int i) {
        System.out.println("Class B - overridden method with int: " + i);
    }
}
public class C {
    public static void main(String[] args) {
        B obj = new B();
        obj.method(10);      // Calls overridden method(int)
        obj.method(5.5);     // Calls overloaded method(double)
    }
}