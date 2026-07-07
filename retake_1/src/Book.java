public class Book {
    public String title;
    public String author;
    String isbn;
    private boolean isavailable;
    int year;

    public Book(String title, String author, String isbn, boolean isavailable, int year){
        this.title=title;
        this.author=author;
        this.isbn=isbn;
        this.isavailable=isavailable;
        this.year=year;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return isavailable; }

    public void setAvailable(boolean available) {
        this.isavailable = available;
    }

    public void borrowBook() {
        if (isavailable) {
            isavailable = false;
            System.out.println("Книгу \"" + title + "\" выдали");
        } else {
            System.out.println("Книга \"" + title + "\" уже занята");
        }
    }

    public void returnBook() {
        isavailable = true;
        System.out.println("Книгу \"" + title + "\" вернули");
    }

    public void displayInfo() {
        System.out.println(title + " - " + author + " (" + year + ") " + (isavailable ? "Свободна" : "Занята"));
    }
}
