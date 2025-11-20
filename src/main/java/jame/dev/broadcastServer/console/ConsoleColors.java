package jame.dev.broadcastServer.console;

public enum ConsoleColors {
   RESET("\u001B[0m"),
   CYAN("\u001B[36m"),
   RED("\u001B[31m"),
   BLUE("\u001B[34m");

   private final String value;
   ConsoleColors(String value){
      this.value = value;
   }

   public String getValue(){
      return this.value;
   }
}
