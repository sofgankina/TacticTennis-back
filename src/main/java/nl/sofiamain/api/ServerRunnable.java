package nl.sofiamain.api;

import com.sun.net.httpserver.HttpServer;
import lombok.extern.log4j.Log4j2;
import nl.sofiamain.api.auth.AuthHandler;
import nl.sofiamain.api.reg.RegHandler;

import java.io.IOException;
import java.net.InetSocketAddress;

@Log4j2
public class ServerRunnable implements Runnable {
    ServerThreadPoolExecutor stpe = new ServerThreadPoolExecutor();
    int port = 8080;
    HttpServer server;

    @Override
    public void run() {
        log.debug("+run()");
        try {
            server = HttpServer.create(new InetSocketAddress(port), 0);
        } catch (IOException e) {
            log.error("cannot create a server on port " + port, e);
            return;
        }
        server.createContext("/reg/", new RegHandler());


        server.createContext("/auth/", new AuthHandler());
        server.setExecutor(stpe);
        server.start();

        log.debug("-run()");
    }

    int stopdelay = 15;
    public void finish(){
        log.debug("+finish()");
        server.stop(stopdelay);
        log.debug("-finish()");
    }
}
