import java.util.Objects;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;
    private int year;

    public Book(String title, String author, String isbn, boolean isAvailable, int year) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = isAvailable;
        this.year = year;
    }

    public Book() {
        this.title = "None";
        this.author = "None";
        this.isbn = "None";
        this.isAvailable = false;
        this.year = -9999;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void setAvailable(String availability) {
        this.isAvailable = availability.equalsIgnoreCase("A");
    }

    public void displayInfo() {
        System.out.println(title + " - " + author + " (" + year + ") " + (isAvailable ? "Свободна" : "Занята"));
    }


    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }


    public int hashCode() {
        return Objects.hash(isbn);
    }


    public String toString() {
        return "Book{" + "title='" + title + '\'' + ", author='" + author + '\'' + ", isbn='" + isbn + '\'' + '}';
    }
}