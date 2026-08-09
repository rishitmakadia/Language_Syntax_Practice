package com.jdbc.one;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC_Conn {

    // establish conn
    public static Connection getConnection() {

        try {
            // load and register driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/jdbc_1"; // you create it db name, default port mysql 3306
            String user = "root";
            String pwd = "test@123";

            // connection interface, drivermanager class and getConnection method inside it
            return DriverManager.getConnection(url, user, pwd);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // close conn
    public static void close(Connection conn, Statement st, ResultSet rs) {

        try {

            if (rs != null)
                rs.close();

            if (st != null)
                st.close();

            if (conn != null)
                conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}