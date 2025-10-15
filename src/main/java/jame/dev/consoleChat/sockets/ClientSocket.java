package jame.dev.consoleChat.sockets;

import jame.dev.consoleChat.presentation.Chat;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Logger;

public class ClientSocket {
   private Socket socket;
   private DataInputStream in;
   private DataOutputStream out;
   private static final Logger log = Logger.getLogger(ClientSocket.class.getName());

   public ClientSocket(String address, int port) {
      try {
         this.socket = new Socket(address, port);
         this.in = new DataInputStream(socket.getInputStream());
         this.out = new DataOutputStream(socket.getOutputStream());
         Thread.ofVirtual().start(this::handleResponse);
      } catch (IOException e) {
         log.severe("Can't open the connection with the server" + e);
      }
   }

   private void handleResponse() {
      while(true){
         try{
            String line = in.readUTF();
            System.out.println(line);
         }catch (IOException e) {
            System.out.println("Connection closed.");
            break;
         }
      }
   }

   public void sendName(String name){
      String msg = "/name %s".formatted(name);
      try{
         out.writeUTF(msg);
         out.flush();
      }catch (IOException e){
         log.severe("Can't write name to the server. ");
      }
   }
   public void sendMessage(String message) {
      try {
         out.writeUTF(message);
         out.flush();
      } catch (IOException e) {
         log.severe("Can't write to the server." + e);
      }
   }

   public void privateMsg(String to, String from, String message){
      String msg = "/private %s %s: %s".formatted(to, from, message);
   }


   public void close() {
      try {
         socket.close();
      } catch (IOException e) {
         log.severe("Can't close the connection." + e);
      }
   }

   public static void main(String[] args) {
      new Chat();
   }
}
