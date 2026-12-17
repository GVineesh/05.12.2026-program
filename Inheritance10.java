
class LibraryItem {
    int id, year;
    String title;
    static int count = 0;

    // Full constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    // Placeholder constructor
    LibraryItem() {
        this(0, "Unknown", 0);
    }

    // Copy constructor
    LibraryItem(LibraryItem l) {
        this(l.id, l.title, l.year);
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        isRestricted = restricted;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
        System.out.println("Cannot be borrowed");
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issue, String publisher) {
        super(id, title, year);
        issueNumber = issue;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

public class Inheritance10 {
    public static void main(String[] args) {

        LibraryItem items[] = {
            new Book(1, "Java", 2024, "James", 300),
            new ReferenceBook(2, "AI", 2025, "John",
                              500, 2, true),
            new Magazine(3, "Science", 2026, 10, "ABC")
        };

        System.out.println("LIBRARY DETAILS");

        for (LibraryItem l : items) {
            l.display();

            System.out.println("Late Fee: Rs." + l.lateFee(5));
            System.out.println("----------------");
        }

        // Corrected count statement
        System.out.println("Total Items Created: " + LibraryItem.count);
    }
}

