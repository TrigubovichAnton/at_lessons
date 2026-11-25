package teach.me.skills.lesson21.homework21;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int retryCount = 0;
    private static final int maxRetryCount = 3;

    //Переопределяем метод
    @Override
    public boolean retry(ITestResult result){
        if(retryCount <maxRetryCount){
            retryCount++;
            return true;
        }
        return false;
    }
}
