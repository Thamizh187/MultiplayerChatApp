package com.chat.thread;

import com.chat.dao.MessageDAO;

public class MessageReceiver extends Thread {

    private String user;
    private String friend;

    public MessageReceiver(String user,String friend) {

        this.user=user;
        this.friend=friend;

    }

    public void run() {

        MessageDAO dao = new MessageDAO();

        while(true) {

            try {

                Thread.sleep(5000);

                System.out.println("\n--- Checking New Messages ---");

                dao.showChatHistory(user,friend);

            } catch (Exception e) {

                e.printStackTrace();
            }

        }

    }

}