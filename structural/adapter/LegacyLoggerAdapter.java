package structural.adapter;

public class LegacyLoggerAdapter implements LoggerInterface{

    LegacyLogger logger;

    public LegacyLoggerAdapter() {
        this.logger = new LegacyLogger();
    }

    int getLevel(LoggingLevels levels) {
        switch (levels) {
            case INFO:
                return 0;
            case WARN:
                return 1;
            case ERROR:
                return 2;
            default:
                return 3;
        }
    }

    @Override
    public void log(String message, LoggingLevels levels) {
        int level = getLevel(levels);
        message = "[ADAPTED] " + message;
        logger.log(message, level);
    }
}
