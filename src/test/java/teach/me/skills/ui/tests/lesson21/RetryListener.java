package teach.me.skills.ui.tests.lesson21;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryListener implements IRetryAnalyzer {
    private int count = 0;
    private static final int MAX_TRY = 3; // Сколько раз перезапускать

    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess() && count < MAX_TRY) {
            count++;
            return true; // Возвращаем true, чтобы запустить тест снова
        }
        return false; // Больше не перезапускаем
    }
}