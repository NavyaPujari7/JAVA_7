// concsructor overloading: create a book class with fields title and author.provide two constructors:one that takes both title and author, and a second that takes only title and sets the author to "unknomwn".
// input/output


class Book {
    String title;
    String author;
    // Constructor with title and author
    Book(String t, String a) {
        title = t;
        author = a;
    }
    // Constructor with only title
    Book(String t) {
        title = t;
        author = "unknown";
    }
    void display() {
        System.out.println(title + " - " + author);
    }
    public static void main(String[] args) {
        Book b1 = new Book("Harry Potter", "J.K. Rowling");
        Book b2 = new Book("Mystery Book");
        b1.display();
        b2.display();
    }
}