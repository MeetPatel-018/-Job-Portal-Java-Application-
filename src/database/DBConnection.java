package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnection {
    private static Connection con = null;
    private static final String dburl = "jdbc:mysql://localhost:3306/project";
    private static final String dbuser = "root";
    private static final String dbpass = "";
    private static final String driverName = "com.mysql.cj.jdbc.Driver";

    public static Connection getConnection() throws Exception {
        if (con == null || con.isClosed()) {
            Class.forName(driverName);
            con = DriverManager.getConnection(dburl, dbuser, dbpass);
        }
        return con;
    }

    public static void closeConnection() throws Exception {
        if (con != null && !con.isClosed()) {
            con.close();
        }
    }

    public static PreparedStatement prepareStatement(String sql) throws Exception {
        return getConnection().prepareStatement(sql);
    }

    public static void testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null) {
                System.out.println("Connection successful");
            } else {
                System.out.println("Connection failed");
            }
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
