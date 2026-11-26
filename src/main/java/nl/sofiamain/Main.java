package nl.sofiamain;

import lombok.extern.log4j.Log4j2;
import nl.sofiamain.api.ServerRunnable;

@Log4j2
public class Main {
    public static void main(String[] args){

        Thread serverThread = new Thread(new ServerRunnable());
        serverThread.start();

        while(true){}
    }
}
