package dao;

import java.sql.*;

public class UserDAO {

    /** Trả về full_name nếu đúng tài khoản, ngược lại null */
    public String verify(String username, String password) {
        String sql = "SELECT full_name FROM users WHERE username=? AND password=? LIMIT 1";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("full_name");
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}