package jame.dev.consoleChat.sockets;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

   private ServerSocket server;
   private ExecutorService executorService;

   public Server(int port) {
      try {
         server = new ServerSocket(port);
         executorService = Executors.newCachedThreadPool();
      } catch (IOException e) {
         throw new RuntimeException("Can't build the server.", e);
      }
   }

   public synchronized void showResponses() {
      try {
         while (true) {
            Socket socket = server.accept();
            executorService.submit(() -> handleClient(socket));
         }
      } catch (IOException e) {
         throw new RuntimeException("Can't accept the connection.", e);
      }
   }

   private void handleClient(Socket socket){
      try(BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
          PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {
         String line;
         while((line = reader.readLine()) != null){
            System.out.println("received: " + line);
            if(line.equals("quit")){
               writer.println("Server closed.");
               break;
            }
            System.out.println(line);
            writer.println(line);
         }
      } catch (IOException e) {
         throw new RuntimeException(e);
      }finally {
         try {
            socket.close();
            System.out.println("Client disconnected.");
         } catch (IOException e) {
            System.out.println(e.getMessage());
         }
      }
   }

   public static void main(String[] args) {
      Server server = new Server(8080);
      server.showResponses();
   }
}
