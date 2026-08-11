package Initilaizer;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ResultCaptureListener implements ITestListener {

    @Override
    public void onStart(org.testng.ITestContext context) {
        ExecutionResultStore.clearAll();
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExecutionResultStore.PASSED.add(result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExecutionResultStore.FAILED.add(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExecutionResultStore.SKIPPED.add(result.getMethod().getMethodName());
    }

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		
	}
}

