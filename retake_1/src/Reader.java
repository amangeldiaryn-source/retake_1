import java.util.ArrayList;

public class Reader extends Member {
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public Reader(String name, int id, String phone) {
        super(name, id, phone);
        this.role = "Читатель";
    }

    public void takeBook(Book book) {
        if (book.isAvailable()) {
            borrowedBooks.add(book);
            book.setAvailable(false);
            System.out.println(name + " взял книгу: " + book.getTitle());
        } else {
            System.out.println("Книга " + book.getTitle() + " сейчас недоступна.");
        }
    }

    public void displayBorrowedBooks() {
        System.out.println("Книги на руках у " + name + " :");
        if (borrowedBooks.isEmpty()) {
            System.out.println("Нет взятых книг");
            return;
        }
        for (Book book : borrowedBooks) {
            System.out.println("- " + book.getTitle());
        }
    }
}