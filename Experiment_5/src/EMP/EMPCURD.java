package EMP;

import java.sql.Connection;
import java.sql.DriverManager;

public class EMPCURD {

    Connection con;

    public Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "Arpit@2026");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}