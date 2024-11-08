package raf.draft.dsw.controller.messagegenerator;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoggerFactory {
    public static Logger createLogger(String loggerType)  {
        switch (loggerType) {
            case "CONSOLE" :
                return new ConsoleLogger();

            case "FILE":
                return new FileLogger();
            default :
                return null;

        }
    }
}
