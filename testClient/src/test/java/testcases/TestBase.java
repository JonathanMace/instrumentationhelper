package testcases;

import boundarydetection.tracker.AccessTracker;
import org.apache.commons.io.output.TeeOutputStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestInstance;
import testcases.VerificationInterface.Verifier;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestBase {
    private OutputStream out;

    @BeforeEach
    public void prepare(TestInfo testInfo) throws IOException {
        Method method = testInfo.getTestMethod().get();
        out = new FileOutputStream(this.getClass().getSimpleName() + ':' + method.getName() + "_track.json");
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        TeeOutputStream m = new TeeOutputStream(out, stream);
        AccessTracker.setDebugOutputStream(m);
        Verifier.setStream(stream);

        AccessTracker.resetTracking();
        AccessTracker.startTask();
    }


    @AfterEach
    public void close(TestInfo testInfo) throws IOException, InterruptedException {
        out.close();
        AccessTracker.stopTask();
    }
}
