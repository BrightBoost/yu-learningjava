package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class SelectSomething {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("root");

        String insertSql = "SELECT * FROM Products WHERE ProductName LIKE ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertSql);)
        {
            System.out.println("What product are you looking for?");
            String product = scanner.nextLine();
            stmt.setString(1, "%" + product + "%");

            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    System.out.println("Product: " + rs.getString("ProductName"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
