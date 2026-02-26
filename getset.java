//Getters and setters: create a person class with a private age field.Add a public setAge(int a) method that only allows non-negative values.Add a public getAge() method.Demonstrate setting a valid and an invalid age.
//input:none
//output: the age after attempting valid and invalid updates

class Person {
    private int age;
    public void setAge(int a) {
        if (a >= 0) {
            age = a;
        } else {
            System.out.println("Invalid age. Age cannot be negative.");
        }
    }
    public int getAge() {
        return age;
    }
    public static void main(String[] args) {
        Person person = new Person();
        person.setAge(25);
        System.out.println("Valid age set: " + person.getAge());
        person.setAge(-5);
        System.out.println("After attempting to set invalid age: " + person.getAge());
    }
}