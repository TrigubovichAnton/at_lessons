package lesson.Test21.Homework21Test;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryListener implements IRetryAnalyzer {
    private int count = 0;
    private static final int MAX_TRY = 3;

    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess() && count < MAX_TRY) {
            count++;
            return true;
        }
        return false;
    }

}
