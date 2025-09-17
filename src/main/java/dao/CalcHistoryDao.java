package dao;

import model.CalcHistory;
import util.CalcDBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CalcHistoryDao {

    // Save a calculation with transaction
    public void saveCalculation(int operationId, double op1, double op2, double result) {
        String sql = "INSERT INTO calc_history (operation_id, operand1, operand2, result) VALUES (?, ?, ?, ?)";
        try (Connection conn = CalcDBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);  // start transaction
            ps.setInt(1, operationId);
            ps.setDouble(2, op1);
            ps.setDouble(3, op2);
            ps.setDouble(4, result);
            ps.executeUpdate();
            conn.commit();             // commit transaction
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Load all calculation history
    public List<CalcHistory> loadHistory() {
        List<CalcHistory> history = new ArrayList<>();
        String sql = "SELECT * FROM calc_history";
        try (Connection conn = CalcDBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                history.add(new CalcHistory(
                        rs.getInt("id"),
                        rs.getInt("operation_id"),
                        rs.getDouble("operand1"),
                        rs.getDouble("operand2"),
                        rs.getDouble("result"),
                        rs.getTimestamp("calc_time")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return history;
    }
}

