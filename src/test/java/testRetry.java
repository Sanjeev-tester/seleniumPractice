import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class testRetry implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int maxRetryCount = 1;
    @Override
    public boolean retry(ITestResult iTestResult){
        if(ITestResult.FAILURE==iTestResult.getStatus()) {
            if (retryCount < maxRetryCount) {
                retryCount++;
                return true;
            }
        }
        return false;
    }
}
