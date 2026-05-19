package face;

public class DatasetMain {

    public static void main(String[] args) {

        DatasetCapture.captureImages(1);

        // ✅ FIXED METHOD NAME
        FaceTrainer.trainModel();

        System.out.println("Dataset + Training Completed ✅");
    }
}