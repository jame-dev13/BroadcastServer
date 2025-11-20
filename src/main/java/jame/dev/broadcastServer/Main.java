package jame.dev.broadcastServer;

import jame.dev.broadcastServer.service.in.ServerService;
import jame.dev.broadcastServer.service.out.ServerServiceImp;

import java.io.IOException;
import java.net.ServerSocket;

public class Main {

   public static void main(String[] args){
     try {
        ServerSocket serverSocket = new ServerSocket(8080);
        final ServerService serverService = new ServerServiceImp(serverSocket);
        serverService.broadcast();
     }catch (IOException e){
        System.out.println("Can't init the server: " + e.getMessage());
     }
   }
}
