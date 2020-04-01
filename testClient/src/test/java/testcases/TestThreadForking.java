package testcases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import testcases.VerificationInterface.MissingDetectionException;
import testcases.VerificationInterface.Verifier;

import java.util.ArrayList;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestThreadForking extends TestBase {

    @Test
    public void forkJoinSingleLocalMessage() throws InterruptedException, MissingDetectionException {
        // Thread n reads the input, input is set as global field in the runnable (see compiled code) and should be detected
        String input = "mess";
        final String[] output = new String[1];
        Thread n = new Thread(new Runnable() {
            @Override
            public void run() {
                String s = "read" + input;
                output[0] = s;
            }
        });
        n.start();
        n.join();
        System.out.println("read output: " + output[0]);
        Verifier.expect("testcases.TestThreadForking$1.val$input");
    }

    @Test
    public void forkJoinMultiLocalMessage() throws InterruptedException, MissingDetectionException {
        List<Thread> workers = new ArrayList<Thread>();
        String input = "mess";
        int count = 5;
        for (int c = 0; c < count; c++) {
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    String s = "read" + input;
                }
            });
            t.start();
            workers.add(t);
        }

        for (Thread worker : workers) {
            worker.join();
        }
        Verifier.expect("testcases.TestThreadForking$2.val$input", count);
    }

}
