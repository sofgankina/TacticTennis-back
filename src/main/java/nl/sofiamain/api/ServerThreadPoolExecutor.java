package nl.sofiamain.api;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ServerThreadPoolExecutor extends ThreadPoolExecutor {

    static int corePoolSize = 3;
    static int maximumPoolSize = 30;
    static long keepAliveTime = 30;
    static TimeUnit unit = TimeUnit.SECONDS;
    static BlockingQueue<Runnable> workQueue = new LinkedBlockingDeque<>();

    public ServerThreadPoolExecutor(){
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue);
    }
}
