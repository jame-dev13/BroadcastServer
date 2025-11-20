package jame.dev.broadcastServer.presentation;

import jame.dev.broadcastServer.service.in.SocketHandlerService;
import jame.dev.broadcastServer.service.out.SocketHandlerImp;

import java.util.Scanner;

public  class Chat {
   private static final Scanner sc = new Scanner(System.in);
   private static final SocketHandlerService service = new SocketHandlerImp("127.0.0.1", 8080);
   public static void start(){
      System.out.println("Enter your name: ");
      String name = sc.nextLine();
      service.sendName(name);
      System.out.println("Type 'bye' to close and exit the chat.");
      String line = "";
      while(!line.contains("bye")){
         System.out.print(": ");
         line = sc.nextLine();
         service.sendMessage("%s: %s".formatted(name, line));
      }
   }

   public static void main(String[] args) {
      Chat.start();
   }
}
