//method returning an object: create a rectangle class. Add a method scale(double factor) that does not modify the current object,but instead returns a *new* rectangle object with scaled dimensions
//input: none.rect1 = new re ctangle(10,20);rect2 = rect1.scale(2.0);
//output:dimensions of rect1 and rect2


class Rectangle {
    double width, height;
    Rectangle(double w, double h) {
        width = w;
        height = h;
    }
    Rectangle scale(double factor) {
        return new Rectangle(width * factor, height * factor);
    }
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle(10, 20);
        Rectangle rect2 = rect1.scale(2.0);
        System.out.println("rect1: " + rect1.width + ", " + rect1.height);
        System.out.println("rect2: " + rect2.width + ", " + rect2.height);
    }
}