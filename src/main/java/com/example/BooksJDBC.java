package com.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class BooksJDBC {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/library"; // replace your_database
        String user = "root";  // your DB username
        String password = "admin"; // your DB password

        try {
            // 1️⃣ Load JDBC Driver (optional for newer versions)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);

            // 3️⃣ Create statement
            Statement stmt = conn.createStatement();

            // 4️⃣ Execute query
            ResultSet rs = stmt.executeQuery("SELECT * FROM books");

            // 5️⃣ Iterate over results
            System.out.println("ID | Title | Author | Published Year | Copies");
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int year = rs.getInt("published_year");
                int copies = rs.getInt("copies");

                System.out.println(id + " | " + title + " | " + author + " | " + year + " | " + copies);
            }

            // 6️⃣ Close connections
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
