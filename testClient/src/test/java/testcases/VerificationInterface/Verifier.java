package testcases.VerificationInterface;

import org.apache.commons.lang3.StringUtils;

import java.io.ByteArrayOutputStream;

public class Verifier {

    private static ByteArrayOutputStream stream;

    public static void setStream(ByteArrayOutputStream st) {
        stream = st;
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
        String s = new String(stream.toByteArray());
        return StringUtils.countMatches(s, part);
    }


//    private void dd(ByteArrayOutputStream s) throws IOException {
//        ObjectMapper m = new ObjectMapper();
//        JsonNode report = m.readTree(new ByteArrayInputStream());
//    }

}
