package lifedrop;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Change lifedrop_db to YOUR exact database name in phpMyAdmin
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/lifedrop_db",
                "root",
                "Blood1234"
            );
            System.out.println("DB CONNECTED!");
            return con;
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "DB CONNECTION FAILED: " + e.getMessage());
            return null;
        }
    }
}