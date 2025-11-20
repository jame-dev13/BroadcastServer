package jame.dev.broadcastServer.console;

public final class ConsoleLog {
   private static ConsoleLog instance;

   private ConsoleLog(){}

   public synchronized static ConsoleLog getInstance(){
      if(instance == null){
         instance = new ConsoleLog();
      }
      return instance;
   }

   public void logSevere(String msg){
      System.out.printf("%s: %s %s%n", ConsoleColors.RED.getValue(), msg, ConsoleColors.RESET.getValue());
   }

   public void logInfo(String msg){
      System.out.printf("%s: %s %s%n", ConsoleColors.CYAN.getValue(), msg, ConsoleColors.RESET.getValue());
   }
}
