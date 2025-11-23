package structural.adapter;

public class Logger implements LoggerInterface{
    @Override
    public void log(String message, LoggingLevels levels) {
        System.out.println("New logger | " + levels + " -> " + message);
    }
}
