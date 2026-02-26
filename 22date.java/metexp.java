import java.util.*;
class metexp {
    class test{
        void display() {
            System.out.println("disp");
        }
        static void print() {
            System.out.println("print");
        }
        }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            metexp m = new metexp();
            metexp.test obj = m.new test();
            obj.display();
            metexp.test.print();
        }
    }