//static methods cannot use this:create a class with int instanceVar = 10; Add static void myMethod() {System.out.println(this.instanceVAr);}.what is the result.
//input: none
//output: the compiler error message.


class use {

    int instanceVar = 10;

    static void myMethod() {
        use obj = new use();   // Create object
        System.out.println(obj.instanceVar);
    }

    public static void main(String[] args) {
        myMethod();
    }
}