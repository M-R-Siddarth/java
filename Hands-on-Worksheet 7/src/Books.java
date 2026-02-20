class Book {
    String title;
    String author;
    boolean available;

    Book(String t, String a) {
        title = t;
        author = a;
        available = true;
    }

    void borrowBook() {
        if (available) {
            available = false;
            System.out.println("Book borrowed successfully");
        } else {
            System.out.println("Book not available");
        }
    }

    void returnBook() {
        available = true;
        System.out.println("Book returned");
    }

    void displayStatus() {
        if (available)
            System.out.println("Status: Available");
        else
            System.out.println("Status: Not Available");
    }
}

public class Books {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James Gosling");

        b1.borrowBook();
        b1.displayStatus();

        b1.returnBook();
        b1.displayStatus();
    }
}