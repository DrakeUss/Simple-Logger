package Dz3;

import java.time.LocalDateTime;

public class SmartLogger implements Logger {
    private int counter;

    public void log(String msg) {
        counter++;
        String errorOrInfo = msg.toLowerCase().contains("error")? "ERROR" : "INFO";


        System.out.println(errorOrInfo +counter + " " + LocalDateTime.now() + " "+ msg);
    }
}
