package logging;

import logging.implementations.ConsoleLogger;
import logging.implementations.ExtentLogger;
import logging.implementations.Log4jLogger;
import java.util.ArrayList;
import java.util.List;

public class FrameworkLogger {

    private static final List<ILogger> loggers = new ArrayList<>();

    static {
        // Register default loggers
        loggers.add(new ExtentLogger());
        loggers.add(new ConsoleLogger());
        loggers.add(new Log4jLogger());
    }

    public static void info(String message) {
        loggers.forEach(logger -> logger.info(message));
    }

    public static void warn(String message) {
        loggers.forEach(logger -> logger.warn(message));
    }

    public static void error(String message) {
        loggers.forEach(logger -> logger.error(message));
    }

    public static void pass(String message) {
        loggers.forEach(logger -> logger.pass(message));
    }

    public static void fail(String message) {
        loggers.forEach(logger -> logger.fail(message));
    }

    public static void fail(Throwable t) {
        loggers.forEach(logger -> logger.fail(t));
    }
}
