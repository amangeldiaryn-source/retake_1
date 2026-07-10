import java.util.ArrayList;
import java.util.Comparator;

public class Library {
    private String name;
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Книга \"" + book.getTitle() + "\" добавлена");
    }

    public void addBook(String title, String author, String isbn, boolean isAvailable, int year){
        Book totime=new Book(title, author, isbn, isAvailable, year);
        books.add(totime);
        System.out.println("Книга \"" + totime.getTitle() + "\" добавлена");
    }


    public void addMember(Member member) {
        members.add(member);
        System.out.println("Зарегистрирован: " + member.getName());
    }

    public void addMember(String name, int id, String phone, String role) {
        Member member;
        if(role.equals("Читатель")){
            member=new Reader(name, id, phone);
        } else {
            member=new Staff(name,id, phone,role);
        }
        members.add(member);
        System.out.println("Зарегистрирован: " + member.getName());
    }

    public boolean isSameBook(Book book1, Book book2) {
        return book1.equals(book2);
    }

    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void sortBooksByAuthor() {
        books.sort(Comparator.comparing(Book::getAuthor));
        System.out.println("\n--- Книги отсортированы по автору ---");
    }

    public void showAvailableBooks() {
        System.out.println("\n=== Свободные книги в " + name + " ===");
        boolean found = false;
        for (Book book : books) {
            if (book.isAvailable()) {
                book.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Нет свободных книг");
    }

    public void showAllBooks() {
        System.out.println("\n=== Все книги в " + name + " ===");
        for (Book book : books) {
            book.displayInfo();
        }
    }

    public void showAllMembers() {
        System.out.println("\n=== Список пользователей " + name + " ===");
        for (Member member : members) {
            member.displayInfo();
        }
    }

    public ArrayList<Member> getMembers(){
        return members;
    }

    public ArrayList<Book> getBooks(){
        return books;
    }
}