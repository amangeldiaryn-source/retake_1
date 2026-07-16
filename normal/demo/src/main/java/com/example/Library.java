package com.example;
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
        addBookToDatabase(book);
    }
    //просто добавляешь книги ну и конечно же добавляешь их в ДБ там просто по дефолту создается таблица с названием книги и в ней уже все данные о книге
    public void addBook(String title, String author, String isbn, boolean isAvailable, int year){
        Book totime=new Book(title, author, isbn, isAvailable, year);
        books.add(totime);
        System.out.println("Книга \"" + totime.getTitle() + "\" добавлена");
        addBookToDatabase(totime);
    }

    //Добавление книг к ДБ
    public void addBookToDatabase(Book book) {
        book.addBookToDatabase();
    }



    //просто добавляешь members
    public void addMember(Member member) {
        members.add(member);
        System.out.println("Зарегистрирован: " + member.getName());
        addMembertoDB(member);
    }

    //Добавление уникальных таблиц и базовых у members

    public void addMembertoDB(Member member) {
        member.addMemberToDB();
    }

    public void adduniqlist(Member member, Book book) {
        if (member instanceof Reader) {
            ((Reader) member).addlistofbookstoDB(book);
        }
    }

    public void adduniqlist(Member member, int dayIndex, double arrivalTime, double departureTime) {
        if (member instanceof Staff) {
            ((Staff) member).addShiftToDatabase(dayIndex, arrivalTime, departureTime);
        }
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
        Book.printallbooks();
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