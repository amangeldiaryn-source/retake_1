package com.example;

import java.util.ArrayList;
import java.util.Comparator;

public class Library {
    private String name;
    private static ArrayList<Book> books=Book.getbooks();
    private static ArrayList<Member> members=Member.getMembers();

    public Library(String name) {
        this.name = name;
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Книга \"" + book.getTitle() + "\" добавлена");
        addBookToDatabase(book);
    }

    public void addBook(String title, String author, String isbn, boolean isAvailable, int year) {
        Book totime = new Book(title, author, isbn, isAvailable, year);
        books.add(totime);
        System.out.println("Книга \"" + totime.getTitle() + "\" добавлена");
        addBookToDatabase(totime);
    }

    public void addBookToDatabase(Book book) {
        book.addBookToDatabase();
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Зарегистрирован: " + member.getName());
        addMembertoDB(member);
    }

    public void addMembertoDB(Member member) {
        if (member != null) {
            member.addMemberToDB();
        }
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

    public void removeMember(Member member) {
        members.remove(member);
        System.out.println("Удален: " + member.getName());
    }

    public boolean isSameBook(Book book1, Book book2) {
        return book1.equals(book2);
    }


    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle() != null && book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void sortBooksByAuthor() {
        books.sort(Comparator.comparing(Book::getAuthor, Comparator.nullsLast(Comparator.naturalOrder())));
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

    public ArrayList<Member> getMembers() {
        if(members.equals(Member.getMembers())){
            return members;
        } else {
            members = Member.getMembers();
            
        }
        return members;
    }

    public ArrayList<Book> getBooks() {
        if(books.equals(Book.getbooks())){
            return books;
        } else {
            books = Book.getbooks();
            
        }
        return books;
    }


    //New method to find a member by ID
    public Member findMemberById(int id) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }
}