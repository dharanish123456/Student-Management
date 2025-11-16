package com.example.sms.app;

import com.example.sms.util.DBConnection;
import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("Connected: " + (con != null && !con.isClosed()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
