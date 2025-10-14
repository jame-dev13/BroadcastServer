package jame.dev.consoleChat.sockets;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Optional;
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
      try {
         String msg;
         while(Optional.ofNullable(msg = in.readUTF()).isPresent()){
            System.out.println(msg);
         }
      } catch (IOException e) {
         log.severe("can't handle the response." + e);
      }
   }

   public void sendMessage(String username, String message) {
      String msg = "[%s]: %s".formatted(username, message);
      try {
         out.writeUTF(msg);
      } catch (IOException e) {
         log.severe("Can't write to the server." + e);
      }
   }

   public void close() {
      try {
         socket.close();
      } catch (IOException e) {
         log.severe("Can't close the connection." + e);
      }
   }
}
