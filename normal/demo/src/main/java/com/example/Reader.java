package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Reader extends Member {
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public Reader(String name, int id, String phone) {
        super(name, id, phone, "Reader");
    }


    public void takeBook(Book book) {
        if (book.isAvailable()) {
            borrowedBooks.add(book);
            book.setAvailable(false);
            addBorrowedBookToDB(book);
            System.out.println(name + " взял книгу: " + book.getTitle());
        } else {
            System.out.println("Книга " + book.getTitle() + " сейчас недоступна.");
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.remove(book)) {
            book.setAvailable(true);
            System.out.println(name + " вернул книгу: " + book.getTitle());
        } else {
            System.out.println(name + " не имеет книги: " + book.getTitle());
        }
    }


    public void addBorrowedBookDirectly(Book book) {
        borrowedBooks.add(book);
        addBorrowedBookToDB(book);
        
    }

    
    public void displayInfo() {
        System.out.println(role + ": " + name + " (ID: " + id + ", тел: " + phone + ")");
    }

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

    public void addMemberToDB() {
        String sql = "INSERT INTO members (name, id, phone, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, id);
            pstmt.setString(3, phone);
            pstmt.setString(4, role);

            pstmt.executeUpdate();
            System.out.println("DB объявляет: Читатель '" + name + "' успешно сохранен в базу данных!");

        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось сохранить читателя в БД.");
            e.printStackTrace();
        }
    }

    // Добавление книги в список взятых книг для читателя в базе данных
    private static final String INSERT_BORROWED_SQL = 
        "INSERT INTO borrowed_books (reader_id, book_isbn) VALUES (?, ?) " +
        "ON DUPLICATE KEY UPDATE reader_id = reader_id";

    public void addlistofbookstoDB(Book book) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_BORROWED_SQL)) {

            pstmt.setInt(1, id);
            pstmt.setString(2, book.getIsbn());

            pstmt.executeUpdate();
            System.out.println("DB объявляет: Книга '" + book.getTitle() + "' успешно добавлена в список взятых книг для читателя '" + name + "'!");

        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось добавить книгу в список взятых книг для читателя.");
            e.printStackTrace();
        }
    }

    public void addBorrowedBookToDB(Book book) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_BORROWED_SQL)) {

            pstmt.setInt(1, id);
            pstmt.setString(2, book.getIsbn());

            pstmt.executeUpdate();
            System.out.println("DB объявляет: Книга '" + book.getTitle() + "' успешно добавлена в список взятых книг для читателя '" + name + "'!");

        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось добавить книгу в список взятых книг для читателя.");
            e.printStackTrace();
        }
    }

    public void saveAllBorrowedBooksToDB() {
        if (borrowedBooks.isEmpty()) {
            System.out.println("Список взятых книг у '" + name + "' пуст. Нечего сохранять.");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_BORROWED_SQL)) {

            conn.setAutoCommit(false);

            for (Book book : borrowedBooks) {
                pstmt.setInt(1, id);
                pstmt.setString(2, book.getIsbn());
                pstmt.addBatch();
            }

            pstmt.executeBatch();
            conn.commit();
            System.out.println("DB объявляет: Все книги на руках у '" + name + "' успешно синхронизированы с БД!");

        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось сохранить весь список взятых книг в БД.");
            e.printStackTrace();
        }
    }

    // Метод для получения информации о читателе из базы данных по его ID
    public static Reader getReaderFromDB(int readerId) {
        String baseSql = "SELECT name, phone FROM members WHERE id = ? AND role = 'Читатель'";
        
        String uniqueSql = "SELECT b.title, b.isbn, b.author, b.year, b.is_available " +
                           "FROM borrowed_books bb " +
                           "JOIN books b ON bb.book_isbn = b.isbn " +
                           "WHERE bb.reader_id = ?";
        Reader reader = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            try (PreparedStatement pstmt = conn.prepareStatement(baseSql)) {
                pstmt.setInt(1, readerId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        String name = rs.getString("name");
                        String phone = rs.getString("phone");
                        reader = new Reader(name, readerId, phone);
                    }
                }
            }

            if (reader != null) {
                try (PreparedStatement pstmt = conn.prepareStatement(uniqueSql)) {
                    pstmt.setInt(1, readerId);
                    try (ResultSet rs = pstmt.executeQuery()) {
                        while (rs.next()) {
                            String title = rs.getString("title");
                            String isbn = rs.getString("isbn");
                            String author = rs.getString("author");
                            int year = rs.getInt("year");
                            boolean isAvailable = rs.getBoolean("is_available");
                            
                            Book book = new Book(title, author, isbn, isAvailable, year);
                            book.setAvailable(false); // книга занята этим читателем
                            
                            
                            reader.addBorrowedBookDirectly(book);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reader;
    }
}