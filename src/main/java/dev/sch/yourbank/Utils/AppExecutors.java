package dev.sch.yourbank.Utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class AppExecutors {
    private static final AtomicInteger DB_EXECUTOR_THREAD_COUNTER = new AtomicInteger(1);
    private static final ExecutorService DBExecutor = Executors.newFixedThreadPool(3, r -> {
        Thread t = new Thread(r);
        t.setName("DBExecutor-"+DB_EXECUTOR_THREAD_COUNTER.getAndIncrement());
        t.setDaemon(false);
        return t;
    });
    private static final AtomicInteger PRELOAD_SCENE_EXECUTOR_THREAD_COUNTER = new AtomicInteger(1);
    private static final ExecutorService preloadSceneExecutor = Executors.newFixedThreadPool(2, r->{
        Thread t = new Thread(r);
        t.setName("Preload-Scene-"+PRELOAD_SCENE_EXECUTOR_THREAD_COUNTER.getAndIncrement());
        t.setDaemon(true);
        return t;
    });
    private static Runnable DBShutdownCallback;
    private static boolean isShutdown = false;

    static{
        Runtime.getRuntime().addShutdownHook(new Thread(()->{
            shutdownDBExecutor();
        }));
    }

    private AppExecutors() {}
    public static ExecutorService getDBExecutor() {return DBExecutor;}
    public static void setDBShutdownCallback(Runnable DBShutdownCallback) {
        AppExecutors.DBShutdownCallback = DBShutdownCallback;
    }


    public static void shutdownDBExecutor() {
        if (isShutdown) return;
        isShutdown = true;
        DBExecutor.shutdown();
        try {
            if (DBExecutor.awaitTermination(5, TimeUnit.SECONDS)){
                if(DBShutdownCallback != null){
                    DBShutdownCallback.run();
                }
            }else{
                DBExecutor.shutdownNow();
                if(DBExecutor.awaitTermination(5, TimeUnit.SECONDS)){
                    if(DBShutdownCallback != null){
                        DBShutdownCallback.run();
                    }else {
                        System.out.println("Is still thread running, task not executed!");
                    }
                }
            }
        }catch (InterruptedException e){
            DBExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public static  ExecutorService getPreloadSceneExecutor() {
        return preloadSceneExecutor;
    }
}
