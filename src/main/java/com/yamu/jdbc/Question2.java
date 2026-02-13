package com.yamu.jdbc;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Question2 {

    public static void main(String[] args) {

        String sql = "SELECT c.category_description, " +
             "AVG(p.price) AS avg_price " +
             "FROM Category c " +
             "JOIN Product p ON c.category_id = p.category_id " +
             "GROUP BY c.category_description";


        try (Connection con = DBConnection.getConnection();
             Statement s = con.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {

                String description = rs.getString("category_description");
                double avgPrice = rs.getDouble("avg_price");

                System.out.println("Category: " + description);
                System.out.println("Average Price: " + avgPrice);
                //System.out.println("----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
