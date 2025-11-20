package jame.dev.broadcastServer.service.out;

import jame.dev.broadcastServer.console.ConsoleLog;
import jame.dev.broadcastServer.service.in.ServerService;
import jame.dev.broadcastServer.util.ExecutorServiceUtil;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;

public class ServerServiceImp implements ServerService {
   private static final ConsoleLog LOGGER = ConsoleLog.getInstance();
   private static final ExecutorService EXECUTOR = ExecutorServiceUtil.getInstance().getExecutorService();
   private final ConcurrentMap<String, BufferedWriter> outputs = new ConcurrentHashMap<>();
   private final ServerSocket server;

   public ServerServiceImp(ServerSocket server) {
      this.server = server;
   }

   @Override
   public void broadcast() {
      try {
         while (!server.isClosed()) {
            LOGGER.logInfo("Server listen on port: " + this.server.getLocalPort());
            final Socket client = server.accept();
            EXECUTOR.submit(() -> handleClient(client));
         }
      } catch (IOException e) {
         LOGGER.logSevere(e.getMessage());
      }
   }

   private void handleClient(Socket client){
      boolean open = true;
      try( client;
           final BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
           final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(client.getOutputStream()))
      ){
         final String name = reader.readLine();
         outputs.putIfAbsent(name, writer);
         String line;
         while(open){
            line = reader.readLine();
            LOGGER.logInfo(line);
            broadcastMsg(name, line);
            if(line.contains("bye")){
               open = false;
               LOGGER.logInfo(name + " leaves the room.");
            }
         }
         try(final BufferedWriter removed = outputs.remove(name)){}
      } catch (IOException e) {
         LOGGER.logSevere(e.getMessage());
      }
   }

   private void broadcastMsg(final String name, final String msg) {
      outputs.forEach((otherName, out) -> {
         try{
            if(!name.equals(otherName)){
               out.write(msg + '\n');
               out.flush();
            }
         } catch (Exception ignored) {}
      });
   }
}
