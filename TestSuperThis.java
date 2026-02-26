//super vs this for methods/fields: parent has void who() printing "parent".child overrides who() to print "child".A method in child, test(),calls this.who() and super.who().
//input: none.create a child object and call test().
//output: messages showing which method was called.



class Parent {
    void who() {
        System.out.println("parent");
    }
}
public class TestSuperThis extends Parent {
    @Override
    void who() {
        System.out.println("child");
    }
    void test() {
        this.who();   // Calls child version
        super.who();  // Calls parent version
    }
    public static void main(String[] args) {
        TestSuperThis obj = new TestSuperThis();
        obj.test();
    }
}

