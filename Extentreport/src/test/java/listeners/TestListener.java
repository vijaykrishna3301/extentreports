package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.ExtentManager;
import logging.FrameworkLogger;

public class TestListener implements ITestListener {


    @Override
    public void onTestSuccess(ITestResult result) {
        FrameworkLogger.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        FrameworkLogger.fail(result.getThrowable());
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        ExtentManager.getExtent().flush();
    }
}
