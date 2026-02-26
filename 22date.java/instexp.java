import java.util.*;
class instexp {
    void display(instexp t) {
        System.out.println("disp");
        System.out.println(t);
    }
    instexp print(instexp z) {
        System.out.println("print");
        return new instexp();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        instexp ob = new instexp();
        instexp obj = new instexp();
        ob.display(obj);
        System.out.println(obj);
        instexp copyob = ob.print(obj);
        System.out.println(copyob);
    }
}