package org.example;

import java.sql.*;
import java.util.Scanner;

public class AuthorsBrowser {
    public static void main(String[] args) {
        String sql = "SELECT * FROM Authors";
        try (Connection c = DatabaseUtil.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("books DB Authors:");
            while (rs.next())
                System.out.println(
                        rs.getInt("AuthorID") + " | " +
                                rs.getString("FirstName") + " " +
                                rs.getString("LastName"));
        } catch (SQLException e) {
            System.out.println(
                    "Connection failed: " + e.getMessage());
        }
        Scanner input = new Scanner(System.in);
        System.out.println("Enter last name prefix to search:");
        String user_input = input.next();
        String sql1 = "SELECT * FROM Authors WHERE LastName LIKE ?";
        try (Connection c = DatabaseUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql1)) {

            ps.setString(1, user_input + "%");

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    System.out.println(
                            rs.getInt("AuthorID") + " | " +
                                    rs.getString("FirstName") + " " +
                                    rs.getString("LastName")
                    );
                }

                if (!found) {
                    System.out.println("No results found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }

        input.close();

    }
}
