package com.example;

import java.sql.*;
import java.time.LocalDate;

public class BooksJDBCPartC {

    static final String URL = "jdbc:mysql://localhost:3306/library?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASSWORD = "admin";

    public static void borrowBook(int bookId, String borrower) {
        String updateBookQuery = "UPDATE books SET copies = copies - 1 WHERE id = ? AND copies > 0";
        String insertLoanQuery = "INSERT INTO loans (book_id, borrower_name, loan_date) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            // 1️⃣ Start transaction
            conn.setAutoCommit(false);

            try (PreparedStatement updateBook = conn.prepareStatement(updateBookQuery);
                 PreparedStatement insertLoan = conn.prepareStatement(insertLoanQuery)) {

                // Decrement copies
                updateBook.setInt(1, bookId);
                int rowsAffected = updateBook.executeUpdate();

                if (rowsAffected == 0) {
                    // No copies available
                    System.out.println("Book not available for borrowing.");
                    conn.rollback(); // undo any changes
                    return;
                }

                // Insert loan record
                insertLoan.setInt(1, bookId);
                insertLoan.setString(2, borrower);
                insertLoan.setDate(3, Date.valueOf(LocalDate.now()));
                insertLoan.executeUpdate();

                // 2️⃣ Commit transaction
                conn.commit();
                System.out.println("Book borrowed successfully by " + borrower);

            } catch (SQLException e) {
                conn.rollback(); // rollback if any exception occurs
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        borrowBook(1, "Alice");
        borrowBook(2, "Bob");
    }
}

