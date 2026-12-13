package com.smartqueue;

import java.sql.*;

public class DB {

    public static Connection get() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/smartqueue",
            "root",
            "Arpit@2026"
        );
    }
}