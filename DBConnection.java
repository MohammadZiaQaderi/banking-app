

import java.sql.*;
import java.util.*;

public class DBConnection {
    static Connection conn;
    public static Connection getConn() {
        try {
            Map<String, String> env = EnvLoader.loadEnv(".env");

            String url = String.format(
                "jdbc:mysql://%s:%s/%s",
                env.get("DB_HOST"),
                env.get("DB_PORT"),
                env.get("DB_NAME")
            );
            String user = env.get("DB_USER");
            String pass = env.get("DB_PASS");
            conn = DriverManager.getConnection(url, user, pass);
            return conn;
        } catch (Exception e) {
            System.out.println("Connection failed:");
            e.printStackTrace();
            return conn;
        }
    }
}
