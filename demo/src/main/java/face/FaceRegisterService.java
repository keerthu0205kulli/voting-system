package face;

public class FaceRegisterService {

    public static void register(int userId) {

        DatasetCapture.captureImages(userId);

        FaceTrainer.trainModel();

        System.out.println("✅ Face Registered");
    }
}