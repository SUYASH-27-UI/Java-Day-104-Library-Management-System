
import java.util.ArrayList;
import java.util.Scanner;

class Book {

    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    void display() {
        System.out.println(
            id + " | " + title + " | " + author
            + " | " + (issued ? "Issued" : "Available")
        );
    }
}

public class Main {

    static ArrayList<Book> books = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static Book findBook(int id) {

        for (Book book : books) {
            if (book.id == id) {
                return book;
            }
        }

        return null;
    }

    static void addBook() {

        System.out.print("Enter book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findBook(id) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        System.out.print("Enter book title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter author name: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Fields cannot be empty!");
            return;
        }

        books.add(new Book(id, title, author));

        System.out.println("Book added successfully!");
    }

    static void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        System.out.println("\nID | TITLE | AUTHOR | STATUS");

        for (Book book : books) {
            book.display();
        }
    }

    static void searchBook() {

        System.out.print("Enter book ID: ");
        int id = sc.nextInt();

        Book book = findBook(id);

        if (book != null) {
            System.out.println("Book found:");
            book.display();
        } else {
            System.out.println("Book not found!");
        }
    }

    static void issueBook() {

        System.out.print("Enter book ID to issue: ");
        int id = sc.nextInt();

        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
        } else if (book.issued) {
            System.out.println("Book is already issued!");
        } else {
            book.issued = true;
            System.out.println("Book issued successfully!");
        }
    }

    static void returnBook() {

        System.out.print("Enter book ID to return: ");
        int id = sc.nextInt();

        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
        } else if (!book.issued) {
            System.out.println("Book was not issued!");
        } else {
            book.issued = false;
            System.out.println("Book returned successfully!");
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Enter a valid number!");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
