import java.util.*;
public class met {
    void display(){
        System.out.println("disp");
        return;
    }
    int play() {
        return 10;
    }
    double walk(int km) {
        return km+10;
    }
    void speak(int time) {
        System.out.println(time);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        met m = new met();
        m.display();
    }
}