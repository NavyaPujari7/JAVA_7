//final instance variable:create a class with a final int ID. initilialize it in the constructor.in a method, try to change it(ID=2).what is the result.
//input: none
//output: a description of the compiler error.


class FinalID {
    final int ID;
    FinalID(int id) {
        this.ID = id;  // Initialize final variable in constructor
    }
    void changeID() {
        // ID = 2;  // This will cause a compile-time error because ID is final
    }
    public static void main(String[] args) {
        FinalID obj = new FinalID(1);
        System.out.println("Initial ID: " + obj.ID);
        // obj.changeID();  // Uncommenting this line will cause a compile-time error
    }
}