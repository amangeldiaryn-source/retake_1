import java.util.ArrayList;

public class Reader extends Member {
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public Reader(String name, int id, String phone) {
        this.name = name;
        this.id = id;
        this.phone = phone;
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

    public void displayInfo() {
        System.out.println(role + ": " + name + " (ID: " + id + ", тел: " + phone + ")");
    }




    public String getName() { return name; }
    public int getId() { return id; }
    public String getPhone() { return phone; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }


    @Override
    public String toString() {
        return "Member{" + "name='" + name + '\'' + ", id=" + id + ", role='" + role + '\'' + '}';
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