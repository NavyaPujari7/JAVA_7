//constructor
//method(special)
//same name as class
//no return type
//used to assign valuesa
//when we create object constructor will call


import java.util.*;

class cons {

    cons() {
    }

    cons(double amount) {
        System.out.println(amount);
        System.out.println("double");
    }

    cons(int amount, int gst) {
        System.out.println(amount + gst);
    }

    cons(String amount, int gst) {
        System.out.println(amount + gst);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        cons ob = new cons(100);        // int → no matching constructor
        cons obj = new cons(100.34);    // double constructor
    }
}