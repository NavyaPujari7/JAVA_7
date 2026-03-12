import java.util.Stack;
class Vec {
    public static void main(String[] args) {
        Stack<Integer> al = new Stack<Integer>();
        //LFO
        al.push(10);
        al.push(20);
        al.push(30);
        System.out.println(al.pop());
        System.out.println(al.peek());
        System.out.println(al.isEmpty());
    }
}