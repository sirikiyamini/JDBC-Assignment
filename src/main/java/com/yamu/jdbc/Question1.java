package com.yamu.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Question1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Enter Product id: ");
            int prod_Id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Product name: ");
            String newName = sc.nextLine();

            String sql = "UPDATE Product SET prod_name=? WHERE prod_id=?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, newName);
                ps.setInt(2, prod_Id);   

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product updated successfully!");
                } else {
                    System.out.println("No product found with given ID.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close(); 
    }
}
