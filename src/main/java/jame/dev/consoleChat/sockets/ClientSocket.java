package jame.dev.consoleChat.sockets;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientSocket {
   private Socket socket;
   private BufferedReader reader;
   private PrintWriter writer;

   public ClientSocket(String address, int port) {
      try {
         this.socket = new Socket(address, port);
         this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
         this.writer = new PrintWriter(socket.getOutputStream(), true);
         Thread.ofVirtual().start(() -> {
            try{
               String msg;
               while ((msg = reader.readLine()) != null){
                  System.out.println(msg);
               }
            }catch (IOException e){
               System.out.println(e.getMessage());
            }
         });
      } catch (IOException e) {
         throw new RuntimeException("Can't init Socket client.", e);
      }
   }

   public void sendMessage(String username, String message) {
      String msg = "[%s]: %s".formatted(username, message);
      writer.println(msg);
   }

   public void close() {
      try {
         socket.close();
      } catch (IOException e) {
         e.printStackTrace();
      }
   }
}
