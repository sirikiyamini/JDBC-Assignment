package com.yamu.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
public class Question5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try(Connection con=DBConnection.getConnection()){
            con.setAutoCommit(false);
            System.out.print("Enter First Product ID: ");
            int prod1 = sc.nextInt();
            System.out.print("Enter Quantity for First Product: ");
            int qty1 = sc.nextInt();

            System.out.print("Enter Second Product ID: ");
            int prod2 = sc.nextInt();
            System.out.print("Enter Quantity for Second Product: ");
            int qty2 = sc.nextInt();

            String updateStock = "UPDATE Product SET stock = stock - ? WHERE prod_id = ?";
            String insertSale = "INSERT INTO Sales (prod_id, quantity) VALUES (?, ?)";
            try (PreparedStatement psUpdate = con.prepareStatement(updateStock);
                 PreparedStatement psInsert = con.prepareStatement(insertSale)) {

                // First product
                psUpdate.setInt(1, qty1);
                psUpdate.setInt(2, prod1);
                psUpdate.executeUpdate();

                psInsert.setInt(1, prod1);
                psInsert.setInt(2, qty1);
                psInsert.executeUpdate();

                // Second product
                psUpdate.setInt(1, qty2);
                psUpdate.setInt(2, prod2);
                psUpdate.executeUpdate();

                psInsert.setInt(1, prod2);
                psInsert.setInt(2, qty2);
                psInsert.executeUpdate();

                // Commit if all successful
                con.commit();
                System.out.println("Transaction successful. Changes committed.");

            } catch (Exception e) {

                // Rollback if error occurs
                con.rollback();
                System.out.println("Transaction failed. Rolled back.");
                e.printStackTrace();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
