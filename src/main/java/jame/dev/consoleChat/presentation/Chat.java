package jame.dev.consoleChat.presentation;

import jame.dev.consoleChat.sockets.ClientSocket;

import java.util.Scanner;

public class Chat {
   private static final Scanner sc = new Scanner(System.in);
   public Chat(){
      start();
   }

   private void start(){
      ClientSocket client = new ClientSocket("127.0.0.1", 8080);
      System.out.println("Enter your name: ");
      String name = sc.nextLine();
      String line = "";
      System.out.print(": ");
      while(!(line).contains("bye")){
         line = sc.nextLine();
         client.sendMessage(name, line);
      }
      client.close();
   }

   public static void main(String[] args) {
      new Chat();
   }
}
