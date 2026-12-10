package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class InsertSomething {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername("root");
        dataSource.setPassword("root");

        String insertSql = "INSERT INTO language (name, last_update) VALUES (?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertSql);)
        {
            System.out.println("What language do you want to add?");
            String language = scanner.nextLine();
            stmt.setString(1, language);
            stmt.setDate(2, Date.valueOf(LocalDate.now()));

            int rowsAffected = stmt.executeUpdate();
            if(rowsAffected != 1) {
                throw new SQLException("update didnt work somehow");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
