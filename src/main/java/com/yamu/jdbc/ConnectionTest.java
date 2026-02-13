package com.yamu.jdbc;

import java.sql.Connection;

public class ConnectionTest {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                System.out.println("Connected to SQL Server successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
