package jame.dev.broadcastServer.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceUtil {
   private static ExecutorServiceUtil instance;
   private static final ExecutorService EXECUTOR_SERVICE = Executors.newVirtualThreadPerTaskExecutor();
   private ExecutorServiceUtil(){}

   public static synchronized ExecutorServiceUtil getInstance(){
      if(instance == null){
         instance = new ExecutorServiceUtil();
      }
      return instance;
   }

   public ExecutorService getExecutorService(){
      return EXECUTOR_SERVICE;
   }

}
