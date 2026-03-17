package com.chat.dao;

import com.chat.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MessageDAO {

    public void sendMessage(String sender, String receiver, String message) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO messages(sender,receiver,message) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, sender);
            ps.setString(2, receiver);
            ps.setString(3, message);

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }

    }

    public void showChatHistory(String user1, String user2) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM messages WHERE " +
                    "(sender=? AND receiver=?) OR (sender=? AND receiver=?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user1);
            ps.setString(2, user2);
            ps.setString(3, user2);
            ps.setString(4, user1);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nChat History\n");

            while(rs.next()) {

                System.out.println(
                        rs.getString("sender") +
                        " : " +
                        rs.getString("message")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}