// chainig constructor with this(): in a box class, create a constructor box(int i, int w, int h). create a no-arg constructor that calls the main constructor with default values,e.h,this(1,1,1)
//input: none,instance new box() and new box(5,6,7)
//output: the dimension of the box




class Box {
    int l, w, h;
    Box(int l, int w, int h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }
    Box() {
        this(1, 1, 1);   // default values
    }
    void display() {
        System.out.println("Dimensions: " + l + " " + w + " " + h);
    }
    public static void main(String[] args) {
        Box b1 = new Box();          // calls no-arg constructor
        Box b2 = new Box(5, 6, 7);   // calls parameterized constructor
        b1.display();
        b2.display();
    }
}