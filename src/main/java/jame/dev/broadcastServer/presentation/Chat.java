package jame.dev.broadcastServer.presentation;

import jame.dev.broadcastServer.console.ConsoleColors;
import jame.dev.broadcastServer.console.ConsoleLog;
import jame.dev.broadcastServer.service.in.ClientStartService;
import jame.dev.broadcastServer.service.in.ServerStartService;
import jame.dev.broadcastServer.service.out.ClientServiceImp;
import jame.dev.broadcastServer.service.out.ServerStartServiceImp;

import java.util.Objects;
import java.util.Set;

public final class Chat {
   private static final int DEFAULT_PORT = 9090;
   private static final String HOST = "127.0.0.1";
   private static final Set<String> OPTIONS = Set.of("-p", "--PORT");
   private static final ConsoleLog LOGGER = ConsoleLog.getInstance();
   private static final ServerStartService server = new ServerStartServiceImp();
   private static final ClientStartService client = new ClientServiceImp();
   private static final String HELP = """
           %s--start%s: Starts the server with the default port.
           %s--start -p <PORT>%s: Starts the server on the specified port. You can also use --PORT,
           but be sure to use only one of the available options.
           %s--connect%s: Connects to the server if there's any running instance.
           %s--connect -p <PORT>%s: Connects to the server through the specified port.
           You can also use --PORT, but use only one option.
           """.formatted(
           ConsoleColors.CYAN.getValue(), ConsoleColors.RESET.getValue(),
           ConsoleColors.CYAN.getValue(), ConsoleColors.RESET.getValue(),
           ConsoleColors.CYAN.getValue(), ConsoleColors.RESET.getValue(),
           ConsoleColors.CYAN.getValue(), ConsoleColors.RESET.getValue()
   );


   public static void start(String[] args) {
      try {
         final String action = args[0];
         switch (action) {
            case "--start" -> {
               if (args.length < 2) {
                  server.start(DEFAULT_PORT);
                  return;
               }
               if (args.length == 2) {
                  LOGGER.logSevere("Port value missing.");
                  System.exit(1);
                  return;
               }
               final Integer port = getPort(args);
               if (Objects.isNull(port)){
                  System.exit(1);
                  return;
               }
               server.start(port);
            }
            case "--help" -> System.out.println(HELP);
            case "--connect" -> {
               if (args.length < 2) {
                  client.start(HOST, DEFAULT_PORT);
                  return;
               }
               if(args.length == 2){
                  LOGGER.logSevere("Port value missing.");
                  System.exit(1);
                  return;
               }
               final Integer port = getPort(args);
               if(Objects.isNull(port)){
                  System.exit(1);
                  return;
               }
               client.start(HOST, port);
            }
            default -> {
               LOGGER.logSevere("There's no action to perform: " + action);
               System.exit(1);
            }
         }
      } catch (IndexOutOfBoundsException e) {
         LOGGER.logSevere("No actions provided.");
         System.exit(1);
      }
   }

   private static Integer getPort(String[] args) {
      final String option = args[1];
      if (!OPTIONS.contains(option)) {
         LOGGER.logSevere("Option not found." + option);
         return null;
      }
      try{
         final int port = Integer.parseInt(args[2]);

         if (!isPortValueValid(port)) {
            LOGGER.logSevere("Invalid port value for input: " + port);
            return null;
         }
         return port;
      }catch (NumberFormatException e){
         LOGGER.logSevere("Format for <PORT> value not valid: Expected number.");
         return null;
      }
   }


   private static boolean isPortValueValid(final int port) {
      return port > 1024 && port < 49151;
   }
}
