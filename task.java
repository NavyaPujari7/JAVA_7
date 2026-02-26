//this as a method argument:create service with process (Task t).in Task,have a method start() that calls services.process(this).
//input:none.
//output: a message from the service.



class Argu {
    public void process(Tasked t) {
        System.out.println("Service is processing the task.");
    }
}
class Tasked {
    public void start() {
        Argu service = new Argu();   // create object
        service.process(this);       // call using object
    }
}
public class task {
    public static void main(String[] args) {
        Tasked t = new Tasked();
        t.start();
    }
}