package jame.dev.broadcastServer.service.out;

import jame.dev.broadcastServer.console.ConsoleLog;
import jame.dev.broadcastServer.service.in.ClientStartService;
import jame.dev.broadcastServer.service.in.SocketHandlerService;

import java.util.Scanner;

public class ClientServiceImp implements ClientStartService {
   private static final ConsoleLog LOGGER = ConsoleLog.getInstance();

   @Override
   public void start(String host, int port) {
      final Scanner sc = new Scanner(System.in);
      final SocketHandlerService service = new SocketHandlerImp(host, port);
      LOGGER.logInfo("Your name: ");
      final String name = sc.nextLine();
      service.sendName(name);
      String line = "";
      while (!line.contains("bye")) {
         System.out.println("- ");
         line = sc.nextLine();
         service.sendMessage("%s: %s".formatted(name, line));
      }
      sc.close();
      service.close();
   }
}
