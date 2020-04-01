package testcases;

import boundarydetection.tracker.AccessTracker;
import org.apache.commons.io.output.TeeOutputStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestInstance;
import testcases.VerificationInterface.Verifier;

import java.io.*;
import java.lang.reflect.Method;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestBase {
    private InputStream out;

    @BeforeEach
    public void prepare(TestInfo testInfo) throws IOException {
        Method method = testInfo.getTestMethod().get();
        Verifier.setStream("./track.json");

        AccessTracker.resetTracking();
        AccessTracker.startTask();
    }


    @AfterEach
    public void close(TestInfo testInfo) throws IOException, InterruptedException {
        AccessTracker.stopTask();
    }
}
