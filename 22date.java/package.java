import java.util.*;
class Package {
    private String name;
    int amount;
    public Package(String name){
        this.name = name;
    }
    public Package() {
    }
    public void set(String name, int amount){
        this.name = name;
        this.amount = amount;
    }
    public void get(){
        System.out.println(name);
        System.out.println(amount);
    }
    public String getName(){
        return name;
    }
}
class amount extends Package{
    public amount(){
        super();   // call parent default constructor
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Package p = new Package();   // now valid
        p.set("HP",50);
        System.out.println(p.getName());
        System.out.println(p.amount);
        amount obj = new amount();
        obj.set("lenovo",75);
        obj.get();
    }
}