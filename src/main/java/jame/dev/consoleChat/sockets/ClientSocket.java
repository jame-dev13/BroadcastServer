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
      } catch (IOException e) {
         throw new RuntimeException("Can't init Socket client.", e);
      }
   }

   public void sendMessage(String username, String message) {
      writer.println(username + ": " + message);
      try {
         String response = reader.readLine();
         System.out.println("Server response: " + response);
      } catch (IOException e) {
         throw new RuntimeException("Can't read response from server.", e);
      }
   }

   public void close() {
      try {
         socket.close();
      } catch (IOException e) {
         e.printStackTrace();
      }
   }
}
