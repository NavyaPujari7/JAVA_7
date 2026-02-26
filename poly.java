//static import: in main, use a static import for java.lang.Math.PI and java.lang.Math.Pow. then use PI 


import static java.lang.Math.pow;
class Poly {
    public static void main(String[] args) {

        // Using static import
        System.out.println(pow(2, 2));

        // Normal way without static import
        System.out.println(Math.pow(4, 4));
    }
}