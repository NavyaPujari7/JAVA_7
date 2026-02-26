//static counter:create a class thing.add a private static int count field and a public static getcount() method. in the constructor,increment the count.in main,create several thing objects and print the count
//input: none
//output: the total number of objects created


class Thing {
    private static int count = 0;
    public Thing() {
        count++;
    }
    public static int getCount() {
        return count;
    }
}
public class Main {
    public static void main(String[] args) {
        Thing t1 = new Thing();
        Thing t2 = new Thing();
        Thing t3 = new Thing();
        Thing t4 = new Thing();
        System.out.println("Total objects created: " + Thing.getCount());
    }
}