package logging.implementations;

import logging.ILogger;

public class ConsoleLogger implements ILogger {
    @Override
    public void info(String message) {
        System.out.println("[INFO] " + message);
    }

    @Override
    public void warn(String message) {
        System.out.println("[WARN] " + message);
    }

    @Override
    public void error(String message) {
        System.err.println("[ERROR] " + message);
    }

    @Override
    public void pass(String message) {
        System.out.println("[PASS] " + message);
    }

    @Override
    public void fail(String message) {
        System.err.println("[FAIL] " + message);
    }

    @Override
    public void fail(Throwable t) {
        System.err.println("[FAIL] " + t.getMessage());
        t.printStackTrace();
    }
}
