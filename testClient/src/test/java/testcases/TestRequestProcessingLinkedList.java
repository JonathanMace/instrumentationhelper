package testcases;

import org.junit.jupiter.api.Test;
import testcases.VerificationInterface.MissingDetectionException;
import testcases.VerificationInterface.Verifier;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestRequestProcessingLinkedList extends  TestRequestProcessingBase{

    @Override
    ExecutorService getExecutorService() {
     return Executors.newFixedThreadPool(4);
    }

    @Override
    @Test
    public void processingMulti() throws ExecutionException, InterruptedException, MissingDetectionException {
        super.processingMulti();
        Verifier.expect("java.util.concurrent.LinkedBlockingQueue$Node.next");
        Verifier.expect("java.util.concurrent.LinkedBlockingQueue$Node.item");
    }



}
