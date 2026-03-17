package com.chat.service;

import com.chat.dao.MessageDAO;

public class ChatService {

    MessageDAO dao = new MessageDAO();

    public void sendMessage(String sender,String receiver,String msg){

        dao.sendMessage(sender,receiver,msg);

        System.out.println("Message Sent!");

    }

    public void showHistory(String user1,String user2){

        dao.showChatHistory(user1,user2);

    }

}