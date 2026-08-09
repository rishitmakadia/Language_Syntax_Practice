package com.jdbc.one;

import java.sql.*;
import java.util.Scanner;

public class JDBC_1 {

    public static void main(String[] args) {

        Connection conn = null;
        Statement st = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            conn = JDBC_Conn.getConnection();
            st = conn.createStatement();

//        String q1="select * from jdbc_1.studentInfo";
//        String q2="INSERT INTO studentInfo(id, sname, sage, scity) VALUES (2, 'abc', 10, 'XYZ')";
//        int rowAffected = st.executeUpdate(q2);
//        if(rowAffected==0){
//            System.out.println("not inserted");
//        }else{
//            System.out.println("inserted");
//        }


            // INSERT
            String insertQuery = "INSERT INTO studentInfo(id, sname, sage, scity) VALUES (?, ?, ?, ?)";

            ps = conn.prepareStatement(insertQuery);

            Scanner scan = new Scanner(System.in);

            System.out.println("Please enter the following details to be stored in DB");

            System.out.print("Enter your id : ");
            int id = scan.nextInt();

            System.out.print("Enter your name : ");
            String name = scan.next();

            System.out.print("Enter your age : ");
            int age = scan.nextInt();

            System.out.print("Enter your city : ");
            String city = scan.next();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, city);

            int rows = ps.executeUpdate();
            System.out.println("Inserted Rows : " + rows);


            // SELECT
            String selectQuery = "SELECT * FROM studentInfo";
            rs = st.executeQuery(selectQuery);

            System.out.println("\n----- Student Records -----");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("sname") + " | " + rs.getInt("sage") + " | " + rs.getString("scity"));
            }

            rs.close();


            // UPDATE
            String updateQuery = "UPDATE studentInfo SET sage=25 WHERE id=3";
            rows = st.executeUpdate(updateQuery);
            System.out.println("\nUpdated Rows : " + rows);


            // DELETE
            String deleteQuery = "DELETE FROM studentInfo WHERE id=3";
            rows = st.executeUpdate(deleteQuery);
            System.out.println("Deleted Rows : " + rows);

            // common method .execute() bool -> true

            // FINAL SELECT
            System.out.println("\n----- Final Records-----");

            rs = st.executeQuery("SELECT * FROM studentInfo");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3) + " | " + rs.getString(4));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            JDBC_Conn.close(conn, st, rs);

        }
    }
}