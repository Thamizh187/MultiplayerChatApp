package com.chat.dao;

import com.chat.config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public void registerUser(String username) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(username) VALUES(?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);

            ps.executeUpdate();

            System.out.println("User Registered");

        } catch (Exception e) {

            System.out.println("User may already exist");

        }

    }

    public boolean userExists(String username) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

}