import java.util.*;
class wrap {
    int laptop=100;
    wrap(){
        System.out.println(laptop);
    }
    wrap (int laptop){
        System.out.println(this.laptop);   //ob.laptop
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        wrap ob = new wrap(200);
        System.out.println(ob.laptop);
        wrap obj = new wrap();

    }
}