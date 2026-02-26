//create a mathutils calss.add an instance mathod add(int a, int b) and a static method multiply(int a,int b).show how each is called from main.
//input: none
//output: the results of the addition and multiplication



class MathUtils {
    int add(int a, int b) {
        return a + b;
    }
    static int multiply(int a, int b) {
        return a * b;
    }
    public static void main(String[] args) {
        MathUtils obj = new MathUtils();   // create object for instance method
        int sum = obj.add(5, 3);           // calling instance method
        int product = MathUtils.multiply(5, 3);  // calling static method
        System.out.println("Addition: " + sum);
        System.out.println("Multiplication: " + product);
    }
}