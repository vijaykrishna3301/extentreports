package logging.implementations;

import logging.ILogger;
import reports.ExtentTestManager;

public class ExtentLogger implements ILogger {
    @Override
    public void info(String message) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().info(message);
        }
    }

    @Override
    public void warn(String message) {
        if (ExtentTestManager.getTest() != null) {
            // Extent doesn't strictly have 'warn' on tests, mapping to 'warning'
            ExtentTestManager.getTest().warning(message);
        }
    }

    @Override
    public void error(String message) {
        if (ExtentTestManager.getTest() != null) {
            // Mapping error -> fail usually, or 'fail' status
            ExtentTestManager.getTest().fail(message);
        }
    }

    @Override
    public void pass(String message) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().pass(message);
        }
    }

    @Override
    public void fail(String message) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().fail(message);
        }
    }

    @Override
    public void fail(Throwable t) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().fail(t);
        }
    }
}
