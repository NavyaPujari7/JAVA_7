//static factory method: create user with a private constructor. Add a public static user createAdmin(String name) that calls the private constructor to create a user with role "ADMIN".
//input: none.
//ouput: details of the created user..


class User {
    private String name;
    private String role;
    private User(String name, String role) {
        this.name = name;
        this.role = role;
    }
    public static User createAdmin(String name) {
        return new User(name, "ADMIN");
    }
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
    }
    public static void main(String[] args) {
        User admin = User.createAdmin("Navya");
        admin.display();
    }
}