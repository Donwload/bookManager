package org.example.repository;

import org.example.model.Book;

import java.sql.*;
import java.util.*;

public class BookRepository implements CrudRepository<Book> {

    private static final String URL = "jdbc:postgresql://postgres:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL JDBC Driver не найден", e);
        }
    }

    @Override
    public Book create(Book book) {
        String sql = "INSERT INTO books (name, author) VALUES (?, ?) RETURNING id";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.name);
            stmt.setString(2, book.author);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                long id = rs.getLong("id");
                return new Book(book.name, book.author, id);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при создании книги", e);
        }
        return null;
    }

    @Override
    public Book read(Long id) {
        if (id == null) {
            return null;
        }
        String sql = "SELECT id, name, author FROM books WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Book(
                        rs.getString("name"),
                        rs.getString("author"),
                        rs.getLong("id")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при чтении книги", e);
        }
        return null;
    }

    @Override
    public Collection<Book> readAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, name, author FROM books";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                books.add(new Book(
                        rs.getString("name"),
                        rs.getString("author"),
                        rs.getLong("id")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при чтении всех книг", e);
        }
        return books;
    }

    @Override
    public Book update(Book book) {
        if (book == null || book.id == null) {
            return null;
        }
        String sql = "UPDATE books SET name = ?, author = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.name);
            stmt.setString(2, book.author);
            stmt.setLong(3, book.id);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                return book;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении книги", e);
        }
        return null;
    }

    @Override
    public boolean delete(Long id) {
        if (id == null) {
            return false;
        }
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении книги", e);
        }
    }

    @Override
    public Collection<Book> readByIds(List<Long> ids) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}