package com.example;

import java.sql.*;

public class BooksJDBCPartB {

    // Database credentials
    static final String URL = "jdbc:mysql://localhost:3306/library?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASSWORD = "admin";

    // 1️⃣ Find books by author safely using PreparedStatement
    public static void findBookByAuthor(String author) {
        String query = "SELECT * FROM books WHERE author = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, author);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\nBooks by " + author + ":");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getInt("published_year") + " | " +
                                rs.getInt("copies")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ Insert 1000 books using loop
    public static void insertBooksLoop() {
        String query = "INSERT INTO books (id, title, author, published_year, copies) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            long start = System.currentTimeMillis();

            for (int i = 1001; i <= 2000; i++) {
                pstmt.setInt(1, i);
                pstmt.setString(2, "Book " + i);
                pstmt.setString(3, "Author " + i);
                pstmt.setInt(4, 2000 + (i % 20));
                pstmt.setInt(5, (i % 10) + 1);

                pstmt.executeUpdate(); // one execution per insert
            }

            long end = System.currentTimeMillis();
            System.out.println("Loop inserts took: " + (end - start) + " ms");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3️⃣ Insert 1000 books using batch
    public static void insertBooksBatch() {
        String query = "INSERT INTO books (id, title, author, published_year, copies) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            long start = System.currentTimeMillis();

            for (int i = 2001; i <= 3000; i++) {
                pstmt.setInt(1, i);
                pstmt.setString(2, "Book " + i);
                pstmt.setString(3, "Author " + i);
                pstmt.setInt(4, 2000 + (i % 20));
                pstmt.setInt(5, (i % 10) + 1);

                pstmt.addBatch(); // add to batch
            }

            pstmt.executeBatch(); // execute all at once

            long end = System.currentTimeMillis();
            System.out.println("Batch inserts took: " + (end - start) + " ms");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // 1️⃣ Test finding books by author
        findBookByAuthor("Author 1");

        // 2️⃣ Insert books using loop
        insertBooksLoop();

        // 3️⃣ Insert books using batch
        insertBooksBatch();
    }
}

