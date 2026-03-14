package Dz3;

public class Main {
    public static void main(String[] args) {
        Logger smartLogger = new SmartLogger();
        smartLogger.log("Smart logger");
        smartLogger.log("Smart logger2");
        smartLogger.log("eRror");
        Logger simpleLogger = new SimpleLogger();
        simpleLogger.log("===Simple===");
    }
}
