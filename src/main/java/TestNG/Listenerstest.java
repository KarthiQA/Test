package TestNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listenerstest implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println("Success Test Pass");
    }
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Rejected");
    }
    @Override
    public void onFinish(ITestContext context) {

        System.out.println("Test completed: Please Exit");
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test begin");
    }


}

