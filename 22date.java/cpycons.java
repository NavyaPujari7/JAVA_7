import java.util.*;

class cpycons {

    int laptop;   // ✅ Field declared

    cpycons() {
        laptop = 200;   // assign value
    }

    cpycons(int value){
        this();
        System.out.println("int parameter");
    }

    cpycons(double num) {
        this((int)num);
        System.out.println("double parameter");
    }

    public static void main(String[] args) {
        cpycons obj = new cpycons(50);
        System.out.println(obj.laptop);
    }
}