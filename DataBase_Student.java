package Student_Managment_System;

import java.sql.*;

public class DataBase_Student {
    static Connection con;
    static Statement stmt;

    static {
        try {
            String url = "jdbc:mysql://localhost:3306/student_mg";
            String user = "root";
            String password = "Karishma";

            con = DriverManager.getConnection(url, user, password);
            stmt = con.createStatement();

        }

        catch (SQLException e) {
            System.out.print(" DBConnection error : " + e.getMessage());
        }
    }

    public static void executeQuery(String query) {
        try {
            stmt.execute(query);

        }

        catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static ResultSet executeSelectQuery(String query) {
        ResultSet rs = null;
        try {
            rs = stmt.executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
          
        }
        return rs;
    }

}
