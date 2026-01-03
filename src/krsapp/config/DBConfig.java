package krsapp.config;

public class DBConfig {
 public static final String HOST = "localhost";
 public static final String PORT = "3306";
 public static final String DB_NAME = "krs_db";
 public static final String USER = "root";
 public static final String PASS = "";

 public static String jdbcUrl() {
 return "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
 + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
 }
}
