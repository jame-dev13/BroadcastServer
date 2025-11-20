package jame.dev.broadcastServer;

import jame.dev.broadcastServer.presentation.Chat;

public class Main {

   public static void main(String[] args){
      try{
         Chat.start(args);
      }catch (IllegalArgumentException e){
         System.out.println("Argument format not valid.");
      }
   }
}
