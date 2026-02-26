interface Laptop1{
    default void display(){
        System.out.println("abs");
    }
    static void display12() {
        System.out.println("abs")
    }
    void print();
}
interface Laptop2 {
    void print1(); //default abstract
}
class a{

}
class Basicc extends a implements Laptop1,Laptop2{
    public void print() {
        System.out.println("basic ");
    }
    public void print1(){
        System.out.println("basic1");
    }
    public static void main(String[] args){
        Basicc ob = new Basicc();
        ob.print();
        ob.display();
    }
}