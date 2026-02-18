package logging.implementations;

import logging.ILogger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4jLogger implements ILogger {

    private static final Logger logger = LogManager.getLogger("FrameworkLogger");

    @Override
    public void info(String message) {
        logger.info(message);
    }

    @Override
    public void warn(String message) {
        logger.warn(message);
    }

    @Override
    public void error(String message) {
        logger.error(message);
    }

    @Override
    public void pass(String message) {
        logger.info("[PASS] " + message);
    }

    @Override
    public void fail(String message) {
        logger.error("[FAIL] " + message);
    }

    @Override
    public void fail(Throwable t) {
        logger.error("[FAIL] Exception occurred", t);
    }
}
