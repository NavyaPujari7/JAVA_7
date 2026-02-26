import java.util.*;
class instan {
    static int price =10;
    int gst = 2;
    void display1() {
        System.out.println(price+gst);
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        instan in = new instan();
        in.display1();
    }
}