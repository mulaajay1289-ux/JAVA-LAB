class Book {
    String title;
    String author;
    double price;

    // Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 100.0;
    }

    // Display Method
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

// Driver Class
class Main {
    public static void main(String[] args) {
        // Your program
    


        Book b1 = new Book();

        Book b2 = new Book("Java", "James", 500);

        Book b3 = new Book("Python", "John");

        b1.display();
        b2.display();
        b3.display();
    }
}