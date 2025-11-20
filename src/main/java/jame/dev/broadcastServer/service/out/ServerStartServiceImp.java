package jame.dev.broadcastServer.service.out;

import jame.dev.broadcastServer.console.ConsoleLog;
import jame.dev.broadcastServer.service.in.ServerService;
import jame.dev.broadcastServer.service.in.ServerStartService;

import java.io.IOException;
import java.net.ServerSocket;

public class ServerStartServiceImp implements ServerStartService {
   private static final ConsoleLog LOGGER = ConsoleLog.getInstance();
   @Override
   public void start(int port) {
      try {
         final ServerSocket server = new ServerSocket(port);
         ServerService service = new ServerServiceImp(server);
         service.broadcast();
      } catch (IOException e) {
         LOGGER.logSevere("Can't start server: " + e.getMessage());
      }
   }
}
