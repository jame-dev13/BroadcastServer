package jame.dev.broadcastServer.service.in;

public interface SocketHandlerService {
   void sendMessage(final String msg);
   void sendName(final String name);
   void close();
}
