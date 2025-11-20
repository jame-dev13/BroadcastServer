package jame.dev.broadcastServer.service.out;

import jame.dev.broadcastServer.console.ConsoleLog;
import jame.dev.broadcastServer.service.in.SocketHandlerService;
import jame.dev.broadcastServer.util.ExecutorServiceUtil;

import java.io.*;
import java.net.Socket;
import java.util.concurrent.ExecutorService;

public class SocketHandlerImp implements SocketHandlerService {

   private static final ConsoleLog LOGGER = ConsoleLog.getInstance();
   private final ExecutorService EXECUTOR = ExecutorServiceUtil.getInstance().getExecutorService();
   private final Socket socket;
   private final BufferedReader reader;
   private final BufferedWriter writer;

   public SocketHandlerImp(final String host, final int port) {
      try {
         this.socket =  new Socket(host, port);
         this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
         this.writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
         EXECUTOR.submit(this::handleResponse);
      } catch (IOException e) {
         throw new RuntimeException(e);
      }
   }


   @Override
   public void sendMessage(String msg) {
      send(msg);
   }

   @Override
   public void sendName(String name) {
      send(name);
   }

   @Override
   public void close() {
      try {
         this.socket.close();
      } catch (IOException e) {
         LOGGER.logSevere(e.getMessage());
      }
   }

   private void handleResponse() {
      try{
         String line;
         while((line = reader.readLine()) != null){
            LOGGER.logInfo(line);
         }
      }catch (IOException e){
         LOGGER.logSevere("Client disconnected: " + e.getMessage());
      }
   }

   private void send(String msg){
      try{
         writer.write(msg);
         writer.newLine();
         writer.flush();
      }catch (IOException e){
         LOGGER.logSevere("Can't write msg to the server." + e.getMessage());
      }
   }
}
