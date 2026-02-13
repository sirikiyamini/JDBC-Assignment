package com.yamu.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.sql.ResultSet;
import java.util.Scanner;
public class Question3{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("Enter Product name: ");
            String name=sc.nextLine();
            System.out.println("Enter the price of a product: ");
            double price=sc.nextDouble();
            System.out.println("Enter the category id: ");
            int category_Id=sc.nextInt();
            System.out.println("Enter stock: ");
            int stock=sc.nextInt();
            String sql = "INSERT INTO Product (prod_name, price, category_id, stock) VALUES (?, ?, ?, ?)";
            try(Connection con=DBConnection.getConnection();
                PreparedStatement ps=con.prepareStatement(sql)){
                    ps.setString(1,name);
                    ps.setDouble(2,price);
                    ps.setInt(3,category_Id);
                    ps.setInt(4,stock);
                    int rows=ps.executeUpdate();
                    if(rows>0){
                        System.out.println("Product inserted successfully");
                    }
                    else{
                        System.out.println("Insertion failed");
                    }
                }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}