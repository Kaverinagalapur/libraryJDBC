package dao;

import model.CalcOperation;
import util.CalcDBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CalcOperationDao {

    // Add new operation
    public void addOperation(String name, String expression) {
        String sql = "INSERT INTO calc_operations (name, expression) VALUES (?, ?)";
        try (Connection conn = CalcDBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, expression);
            ps.executeUpdate();
            System.out.println("Operation added: " + name);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // List all operations
    public List<CalcOperation> listOperations() {
        List<CalcOperation> ops = new ArrayList<>();
        String sql = "SELECT * FROM calc_operations";
        try (Connection conn = CalcDBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                ops.add(new CalcOperation(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("expression")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ops;
    }
}

