package dao;

import java.sql.Connection;

public class TestConnect {
    public static void main(String[] args) {
        try (Connection conn = Database.getConnection()) {
            if (conn != null)
                System.out.println("✅ Kết nối MySQL thành công!");
            else
                System.out.println("❌ Kết nối thất bại!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
