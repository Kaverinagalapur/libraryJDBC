package dao;

import model.Loan;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

public class LoanDao {

    public void borrowBook(int bookId, String borrower) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Check copies
            PreparedStatement check = conn.prepareStatement("SELECT copies FROM books WHERE id = ?");
            check.setInt(1, bookId);
            ResultSet rs = check.executeQuery();
            if (!rs.next() || rs.getInt("copies") <= 0) {
                System.out.println("Book not available!");
                return;
            }

            // Decrement copies
            PreparedStatement update = conn.prepareStatement("UPDATE books SET copies = copies - 1 WHERE id = ?");
            update.setInt(1, bookId);
            update.executeUpdate();

            // Insert loan
            PreparedStatement insertLoan = conn.prepareStatement(
                    "INSERT INTO loans (book_id, borrower_name, loan_date) VALUES (?, ?, CURDATE())");
            insertLoan.setInt(1, bookId);
            insertLoan.setString(2, borrower);
            insertLoan.executeUpdate();

            conn.commit();
            System.out.println("Book borrowed successfully by " + borrower);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int loanId) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Get book id
            PreparedStatement ps = conn.prepareStatement("SELECT book_id FROM loans WHERE loan_id = ?");
            ps.setInt(1, loanId);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                System.out.println("Loan not found!");
                return;
            }
            int bookId = rs.getInt("book_id");

            // Update return date
            PreparedStatement updateLoan = conn.prepareStatement(
                    "UPDATE loans SET return_date = CURDATE() WHERE loan_id = ?");
            updateLoan.setInt(1, loanId);
            updateLoan.executeUpdate();

            // Increment book copies
            PreparedStatement updateBook = conn.prepareStatement(
                    "UPDATE books SET copies = copies + 1 WHERE id = ?");
            updateBook.setInt(1, bookId);
            updateBook.executeUpdate();

            conn.commit();
            System.out.println("Book returned successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void listOverdue() {
        String sql = "SELECT * FROM loans WHERE return_date IS NULL AND loan_date < CURDATE() - INTERVAL 14 DAY";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            List<Loan> overdue = new ArrayList<>();
            System.out.println("LoanID | BookID | Borrower | LoanDate | ReturnDate");
            while (rs.next()) {
                Loan l = new Loan(
                        rs.getInt("loan_id"),
                        rs.getInt("book_id"),
                        rs.getString("borrower_name"),
                        rs.getDate("loan_date"),
                        rs.getDate("return_date")
                );
                overdue.add(l);
                System.out.println(l);
            }

            // Export CSV
            try (FileWriter csv = new FileWriter("overdue_report.csv")) {
                csv.append("LoanID,BookID,Borrower,LoanDate,ReturnDate\n");
                for (Loan l : overdue) csv.append(l.toCSV());
                System.out.println("Overdue report exported to overdue_report.csv");
            } catch (IOException e) { e.printStackTrace(); }

        } catch (SQLException e) { e.printStackTrace(); }
    }
}

