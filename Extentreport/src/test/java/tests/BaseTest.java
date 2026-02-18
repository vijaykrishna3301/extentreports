package tests;

import com.aventstack.extentreports.ExtentTest;
import logging.FrameworkLogger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import reports.ExtentManager;
import reports.ExtentTestManager;

import java.lang.reflect.Method;

public class BaseTest {

    protected ExtentTest classNode;

    @BeforeClass
    public void setUpClass() {
        classNode = ExtentManager.getExtent().createTest(getClass().getSimpleName());
        classNode.info("BeforeClass executed");
    }

    @BeforeMethod
    public void setUpMethod(Method method) {
        ExtentTest methodNode = classNode.createNode(method.getName());
        ExtentTestManager.setTest(methodNode);
        FrameworkLogger.info("BeforeMethod executed for: " + method.getName());
    }

    @AfterMethod
    public void tearDownMethod() {
        FrameworkLogger.info("AfterMethod executed");
        ExtentTestManager.unload();
    }

    @AfterClass
    public void tearDownClass() {
        classNode.info("AfterClass executed");
    }
}
