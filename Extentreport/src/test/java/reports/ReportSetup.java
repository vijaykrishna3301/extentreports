package reports;

import com.aventstack.extentreports.ExtentTest;

public class ReportSetup {

    public static ExtentTest setupClassReport(String className) {
        return ExtentManager.getExtent().createTest(className);
    }

    public static void setupMethodReport(ExtentTest classNode, String methodName) {
        ExtentTest methodNode = classNode.createNode(methodName);
        ExtentTestManager.setTest(methodNode);
    }

    public static void tearDownMethodReport() {
        ExtentTestManager.unload();
    }
}
