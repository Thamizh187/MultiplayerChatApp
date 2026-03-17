package com.chat;

import com.chat.dao.UserDAO;
import com.chat.service.ChatService;
import com.chat.thread.MessageReceiver;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();

        ChatService chatService = new ChatService();

        System.out.println("Enter Username");

        String username = sc.nextLine();

        userDAO.registerUser(username);

        System.out.println("Enter Friend Username");

        String friend = sc.nextLine();

        MessageReceiver receiver = new MessageReceiver(username,friend);

        receiver.start();

        while(true){

            System.out.println("\n1 Send Message");
            System.out.println("2 Show Chat History");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.println("Enter Message");

                    String msg = sc.nextLine();

                    chatService.sendMessage(username,friend,msg);

                    break;

                case 2:

                    chatService.showHistory(username,friend);

                    break;

                case 3:

                    System.exit(0);

            }

        }

    }
}