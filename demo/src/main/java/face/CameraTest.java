package face;

import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_videoio.VideoCapture;
import static org.bytedeco.opencv.global.opencv_imgcodecs.*;

public class CameraTest {

    public static void main(String[] args) {

        VideoCapture cam = new VideoCapture(0);
        Mat frame = new Mat();

        if (!cam.isOpened()) {
            System.out.println("❌ Camera NOT opening");
            return;
        }

        cam.read(frame);

        if (frame.empty()) {
            System.out.println("❌ No frame captured");
        } else {
            imwrite("test.jpg", frame);
            System.out.println("✅ Camera working, image saved");
        }

        cam.release();
    }
}