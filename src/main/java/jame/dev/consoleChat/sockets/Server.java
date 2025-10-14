package jame.dev.consoleChat.sockets;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

   private final ServerSocket server;
   private final ExecutorService executorService;
   private final List<PrintWriter> msg = new CopyOnWriteArrayList<>();

   public Server(int port) {
      try {
         server = new ServerSocket(port);
         executorService = Executors.newCachedThreadPool();
         System.out.println("Server is running on port: " + port);
      } catch (IOException e) {
         throw new RuntimeException("Can't build the server.", e);
      }
   }

   public synchronized void showResponses() {
      try {
         while (true) {
            Socket socket = server.accept();
            executorService.submit(() -> {
               try (
                       BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                       PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
               ) {
                  msg.add(writer);

                  String line;
                  while (!(line = reader.readLine()).equals("quit")) {
                     System.out.println(line);
                     for (PrintWriter pw : msg) {
                        pw.println(line);
                     }
                  }
                  msg.remove(writer);
               } catch (IOException e) {
                  throw new RuntimeException(e);
               } finally {
                  System.out.println("Client disconnected.");
               }
            });
         }
      } catch (IOException e) {
         throw new RuntimeException("Can't accept the connection.", e);
      }
   }

   public static void main(String[] args) {
      Server server = new Server(8080);
      server.showResponses();
   }
}
