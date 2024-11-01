package raf.draft.dsw.controller.messagegenerator;

public class LoggerFactory {
    public static Logger createLogger(String loggerType) throws IllegalAccessException {
        return switch (loggerType) {
            case "CONSOLE" -> new ConsoleLogger();
            case "FILE" -> new FileLogger();
            default -> throw new IllegalAccessException("Nepoznat tip loggera");
        };
    }
}
