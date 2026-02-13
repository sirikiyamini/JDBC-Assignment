package com.yamu.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
//import java.sql.ResultSet;
import java.util.Scanner;
public class Question4{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
            System.out.print("Enter Product ID: ");
            int prodId = sc.nextInt();
            System.out.print("Enter Quantity Sold: ");
            int quantity = sc.nextInt();
            String sql = "INSERT INTO Sales (prod_id, quantity) VALUES (?, ?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, prodId);
                ps.setInt(2, quantity);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    System.out.println("Sale recorded successfully!");
                } else {
                    System.out.println("Sale failed.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
    
