package testcases;


import org.junit.jupiter.api.Test;
import testcases.VerificationInterface.MissingDetectionException;
import testcases.VerificationInterface.Verifier;

import java.util.concurrent.*;

public class TestRequestProcessingArray extends TestRequestProcessingBase {

    @Override
    ExecutorService getExecutorService() {
        return new ThreadPoolExecutor(4, 4, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<Runnable>(10));
    }

    @Override
    @Test
    public void processingMulti() throws ExecutionException, InterruptedException, MissingDetectionException {
        super.processingMulti();
        Verifier.expect("java.util.concurrent.ArrayBlockingQueue.items");
    }

}
