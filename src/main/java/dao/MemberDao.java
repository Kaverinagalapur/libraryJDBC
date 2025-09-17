
package dao;

import util.DBConnection;
import java.sql.*;

public class MemberDao {

    public void addMember(String name) {
        String sql = "INSERT INTO members (name) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.executeUpdate();
            System.out.println("Member added: " + name);
        } catch (SQLException e) { e.printStackTrace(); }
    }
}

