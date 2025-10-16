package jame.dev.consoleChat.sockets;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.logging.Logger;

public final class Server {

   private ServerSocket server;
   private ExecutorService executorService;
   private static final List<DataOutputStream> outputs = new CopyOnWriteArrayList<>();
   private static final ConcurrentMap<String, DataOutputStream> messages = new ConcurrentHashMap<>();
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

   public void showResponses() {
      try {
         while (true) {
            final Socket socket = server.accept();
            executorService.submit(() -> {
               try (
                       final DataInputStream in = new DataInputStream(socket.getInputStream());
                       final DataOutputStream out = new DataOutputStream(socket.getOutputStream()))
               {
                  final String name = in.readUTF().split(" ")[1];
                  messages.putIfAbsent(name, out);
                  String line;
                  while (!(line = in.readUTF()).contains("bye")) {
                     System.out.println(line);
                     for (final Map.Entry<String, DataOutputStream> entry : messages.entrySet()) {
                        if (!entry.getKey().equals(name)) {
                           entry.getValue().writeUTF(line);
                           entry.getValue().flush();
                        }
                     }
                  }
                  messages.remove(name);
               } catch (IOException e) {
                  log.severe("Can't open the stream reader: " + e.getMessage());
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
      final Server server = new Server(8080);
      server.showResponses();
   }
}
