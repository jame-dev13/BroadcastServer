package jame.dev.consoleChat.presentation;

import jame.dev.consoleChat.sockets.ClientSocket;

import java.util.Scanner;

public final class Chat {
   private static final Scanner sc = new Scanner(System.in);
   public Chat(){
      start();
   }

   private void start(){
      ClientSocket client = new ClientSocket("127.0.0.1", 8080);
      System.out.println("Enter your name: ");
      String name = sc.nextLine();
      client.sendName(name);
      System.out.println("Type 'bye' to close and exit the chat.");
      String line = "";
      while(!line.contains("bye")){
         System.out.print(": ");
         line = sc.nextLine();
         client.sendMessage("/public %s: %s".formatted(name, line));
      }
      client.close();
   }

   public static void main(String[] args) {
      new Chat();
   }
}
