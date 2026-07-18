package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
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

    public void addBookToDatabase() {
        String sql = "INSERT INTO books (title, author, isbn, is_available, year) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, isbn);
            pstmt.setBoolean(4, isAvailable);
            pstmt.setInt(5, year);
            
            pstmt.executeUpdate();
            System.out.println("DB объявляет: Книга '" + title + "' успешно сохранена в базу данных!");
            
        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось сохранить книгу в БД.");
            e.printStackTrace();
        }
    }

    public static void printallbooks() {
        // Улучшено: теперь запрашивается и isbn
        String sql = "SELECT title, author, isbn, is_available, year FROM books";
        System.out.println("DB объявляет: Все книги в базе данных:");
        try (Connection conn = DatabaseConnection.getConnection();  
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                String title = rs.getString("title");
                String author = rs.getString("author");
                String isbn = rs.getString("isbn");
                boolean isAvailable = rs.getBoolean("is_available");
                int year = rs.getInt("year");
                System.out.println("Title: " + title + ", Author: " + author + ", ISBN: " + isbn + ", Available: " + isAvailable + ", Year: " + year);
            }
        } catch (SQLException e) {
            System.err.println("DB объявляет: Ошибка при получении всех книг из базы данных.");
            e.printStackTrace();
        }
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return isAvailable; }
    public String getIsbn() { return isbn; }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void setAvailable(String availability) {
        this.isAvailable = availability.equalsIgnoreCase("A");
    }

    public void displayInfo() {
        System.out.println(title + " - " + author + " (" + year + ") [" + isbn + "] " + (isAvailable ? "Свободна" : "Занята"));
    }

    public static ArrayList<Book> getbooks() {
        ArrayList<Book> books = new ArrayList<>();
        String query = "SELECT title, author, isbn, is_available, year FROM books";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet resultSet = stmt.executeQuery()) {

            while (resultSet.next()) {
                String title = resultSet.getString("title");
                String author = resultSet.getString("author");
                String isbn = resultSet.getString("isbn");
                boolean isAvailable = resultSet.getBoolean("is_available");
                int year = resultSet.getInt("year");
                Book book = new Book(title, author, isbn, isAvailable, year);
                books.add(book);
            }
        } catch (SQLException e) {
            System.err.println("DB объявляет: Ошибка при получении всех книг из базы данных.");
            e.printStackTrace();
        }
        return books;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(this.isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Book{" + "title='" + title + '\'' + ", author='" + author + '\'' + ", isbn='" + isbn + '\'' + '}';
    }
}