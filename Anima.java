// in the dogs speak() method, first call the parents speak() method using super.speak(), and then print "Dog barks";
//input: none, create a Dog and call spaek().
//output: both messages.

class Anima {
    void speak() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Anima {
    @Override
    void speak() {
        super.speak();
        System.out.println("Dog extends Anima");
    }
}
class Demo {
    public static void main(String[] args) {
        Dog d = new Dog();   // default constructor
        d.speak();
    }
}