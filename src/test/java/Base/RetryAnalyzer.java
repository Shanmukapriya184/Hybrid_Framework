package Base;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int count = 0;
    private static final int maxRetry = 2;

    @Override
    public boolean retry(ITestResult result) {
        String msg = result.getThrowable().getMessage();

        if (msg.contains("500") || msg.contains("502") || msg.contains("504") || msg.contains("503")) {
            if (count < maxRetry) {
                count++;
                return true;
            }
        }
        return false;
    }


}
