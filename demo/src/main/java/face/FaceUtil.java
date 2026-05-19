package face;
import org.bytedeco.opencv.*;
import java.security.MessageDigest;

public class FaceUtil {

    public static String generateFaceHash(byte[] faceBytes) {

        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(faceBytes);

            StringBuilder hex = new StringBuilder();

            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }

            return hex.toString();

        } catch (Exception e) {
            return null;
        }
    }
}