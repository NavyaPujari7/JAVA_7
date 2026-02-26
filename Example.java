//singleton pattern using static: implement a singleton class.have a private static instance and a public static getinstance() method. the constructor is pribvate.
//input:none.call singleton s1 = singleton.getinstance();singleton s2 = singleton.getinstance(); print s1==s2.
//output: true



class Singleton {
    private static Singleton instance;
    private Singleton() {
        // Prevent object creation from outside
    }
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
public class Example {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println(s1 == s2);
    }
}