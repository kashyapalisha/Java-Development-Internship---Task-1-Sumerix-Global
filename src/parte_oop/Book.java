package parte_oop;

public class Book {

    String title;
    String author;
    double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
    }

    public static void main(String[] args) {

        Book b1 = new Book("Java Programming", "James Gosling", 500);

        b1.displayDetails();
    }
}
