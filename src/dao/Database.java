package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    private static final String URL =
        "jdbc:mysql://127.0.0.1:3306/clothes_store"
      + "?useSSL=false&allowPublicKeyRetrieval=true"
      + "&serverTimezone=UTC&useUnicode=true&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASS = "";   // nếu bạn có mật khẩu, điền vào đây

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}