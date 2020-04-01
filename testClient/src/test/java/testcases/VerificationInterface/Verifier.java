package testcases.VerificationInterface;

import org.apache.commons.lang3.StringUtils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Verifier {

    private static String path;

    public static void setStream(String st) {
        path = st;
    }

    public static void expect(String location) throws MissingDetectionException {
        expect(location, 1);
    }

    public static void expect(String location, int count) throws MissingDetectionException {
        String locStr = "location\":\"" + location + "\"";
        int occur = contains(locStr);
        if (occur < count) throw new MissingDetectionException("only " + occur + " for " + location);
    }

    private static int contains(String part) {
        String s = null;
        try {
            s = new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return StringUtils.countMatches(s, part);
    }


//    private void dd(ByteArrayOutputStream s) throws IOException {
//        ObjectMapper m = new ObjectMapper();
//        JsonNode report = m.readTree(new ByteArrayInputStream());
//    }

}
