import java.util.ArrayList;
public class Library {
    private String name;
    private ArrayList<Book> books;       // список книг
    private ArrayList<Member> members;

    public Library(String name){
        this.name=name;
        books=new ArrayList<>();
        members=new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Книга \"" + book.getTitle() + "\" добавлена");
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Читатель " + member.getName() + " зарегистрирован");
    }
    public void showAllBooks() {
        System.out.println("\n=== Все книги в " + name + " ===");
        for (Book book : books) {
            book.displayInfo();
        }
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
        if (!found) {
            System.out.println("Нет свободных книг");
        }
    }

    public void showAllMembers() {
        System.out.println("\n=== Читатели " + name + " ===");
        for (Member member : members) {
            member.displayInfo();
        }
    }

    public void borrowBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.borrowBook();
                return;
            }
        }
        System.out.println("Книга \"" + title + "\" не найдена");
    }
    public void returnBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.returnBook();
                return;
            }
        }
        System.out.println("Книга \"" + title + "\" не найдена");
    }




}
