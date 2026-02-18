package tests;

import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.*;
import reports.ReportSetup;
import logging.FrameworkLogger;

import java.lang.reflect.Method;

public class LoginTest {

    protected static ExtentTest classNode;

    @BeforeClass
    public synchronized void beforeClass() {
        classNode = ReportSetup.setupClassReport(getClass().getSimpleName());
        classNode.info("BeforeClass executed");
    }

    @BeforeMethod
    public void beforeMethod(Method method) {
        ReportSetup.setupMethodReport(classNode, method.getName());
        FrameworkLogger.info("BeforeMethod executed for: " + method.getName());
    }

    @AfterMethod
    public void afterMethod() {
        FrameworkLogger.info("AfterMethod executed");
        ReportSetup.tearDownMethodReport();
    }

    @AfterClass
    public void afterClass() {
        classNode.info("AfterClass executed");
    }

    @Test
    public void validLogin() {
        FrameworkLogger.info("Valid login test running");
        Assert.assertTrue(true);
    }

    @Test
    public void invalidLogin() {
        FrameworkLogger.info("Invalid login test running");
        Assert.assertTrue(true);
    }

    @Test
    public void invalidLogin1() {
        FrameworkLogger.info("Invalid login1 test running");
        Assert.assertTrue(true);
    }

    @Test
    public void invalidLogin2() {
        FrameworkLogger.info("Invalid login2 test running");
        Assert.assertTrue(true);
    }

    @Test
    public void invalidLogin3() {
        FrameworkLogger.info("Invalid login3 test running");
        Assert.assertTrue(true);
    }
}
