package dao;

import model.Book;
import util.DBConnection;
import java.sql.*;

public class BookDao {

    public void listBooks() {
        String sql = "SELECT * FROM books";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("ID | Title | Author | Year | Copies");
            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("published_year"),
                        rs.getInt("copies")
                );
                System.out.println(b);
            }

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void updateCopies(int bookId, int delta) throws SQLException {
        String sql = "UPDATE books SET copies = copies + ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, delta);
            ps.setInt(2, bookId);
            ps.executeUpdate();
        }
    }
}
