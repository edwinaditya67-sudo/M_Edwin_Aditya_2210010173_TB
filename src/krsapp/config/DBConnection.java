package krsapp.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // WAJIB
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver tidak ditemukan", e);
        }

        return DriverManager.getConnection(
            DBConfig.jdbcUrl(),
            DBConfig.USER,
            DBConfig.PASS
        );
    }
}
