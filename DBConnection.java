package railway;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/railwayDB",
                "root",
                ""
            );

        } catch (Exception e) {
            System.out.println("DB Error: " + e);
        }
        return con;
    }
}
