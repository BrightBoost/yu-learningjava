package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("root");

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM northwind.Products");
             ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString("ProductName");
                    BigDecimal price = rs.getBigDecimal("UnitPrice");
                    System.out.printf("%s: $%.2f%n", name, price);
                }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
