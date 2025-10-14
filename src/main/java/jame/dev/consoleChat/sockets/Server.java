package jame.dev.consoleChat.sockets;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

public final class Server {

   private ServerSocket server;
   private ExecutorService executorService;
   private final List<DataOutputStream> outputs = new CopyOnWriteArrayList<>();
   private static final Logger log = Logger.getLogger(Server.class.getName());

   public Server(int port) {
      try {
         server = new ServerSocket(port);
         executorService = Executors.newCachedThreadPool();
         log.severe("Server running on port: " + port);
      } catch (IOException e) {
         log.severe("Can't start the server." + e);
      }
   }

   public synchronized void showResponses() {
      try {
         while (true) {
            Socket socket = server.accept();
            executorService.submit(() -> {
               try (
                       DataInputStream in = new DataInputStream(socket.getInputStream());
                       DataOutputStream out = new DataOutputStream(socket.getOutputStream()))
               {

                  outputs.add(out);

                  String line;
                  while (!(line = in.readUTF()).contains("bye")) {
                     System.out.println(line);
                     for (DataOutputStream outputStream : outputs) {
                        outputStream.writeUTF(line);
                     }
                  }
                  if(!outputs.isEmpty()){
                     for (DataOutputStream outputStream : outputs) {
                        outputStream.writeUTF(line);
                     }
                  }
                  outputs.remove(out);
               } catch (IOException e) {
                  log.severe("Can't open the stream reader: " + e);
               } finally {
                  System.out.println("Client disconnected.");
               }
            });
         }
      } catch (IOException e) {
         log.severe("Connection failed: " + e);
      }
   }

   public static void main(String[] args) {
      Server server = new Server(8080);
      server.showResponses();
   }
}
