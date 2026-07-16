package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
            System.out.println("DB обьявляеть: Книга '" + title + "' успешно сохранена в базу данных!");
            
        } catch (SQLException e) {
            System.err.println("DB обьявляеть: Не удалось сохранить книгу в БД.");
            e.printStackTrace();
        }
    }



    

    public static void printallbooks(){
        String sql = "SELECT title, author, is_available, year FROM books";
        System.out.println("DB обьявляеть: Все книги в базе данных:");
        try (Connection conn = DatabaseConnection.getConnection();  
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String title = rs.getString("title");
                    String author = rs.getString("author");
                    boolean isAvailable = rs.getBoolean("is_available");
                    int year = rs.getInt("year");
                    System.out.println("Title: " + title + ", Author: " + author + ", Available: " + isAvailable + ", Year: " + year);
                }
            } catch (SQLException e) {
                System.err.println("DB обьявляеть: Ошибка при получении всех книг из базы данных.");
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
        System.out.println(title + " - " + author + " (" + year + ") " + (isAvailable ? "Свободна" : "Занята"));
    }


    public boolean equals(Book B) {
        int a1=hashCode();
        int a2=B.hashCode();
        if(a1==a2){
            return true;
        }else {
            return false;
        }
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;

        Book book = (Book) o;

        if (this.isbn == null) {
            return book.isbn == null;
        } else {
            return this.isbn.equals(book.isbn);
        }
    }

    public int hashCode() {
        return Objects.hash(isbn);
    }

    public String toString() {
        return "Book{" + "title='" + title + '\'' + ", author='" + author + '\'' + ", isbn='" + isbn + '\'' + '}';
    }
}