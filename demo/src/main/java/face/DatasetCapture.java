package face;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_videoio.VideoCapture;
import org.bytedeco.opencv.opencv_objdetect.CascadeClassifier;

import static org.bytedeco.opencv.global.opencv_imgproc.*;
import static org.bytedeco.opencv.global.opencv_imgcodecs.imwrite;

import java.io.File;

public class DatasetCapture {

    public static void captureImages(int userId) {

        String basePath = System.getProperty("user.dir") + "/dataset/";

        new File(basePath + userId).mkdirs();

        VideoCapture cam = new VideoCapture(0);

        CascadeClassifier detector = new CascadeClassifier(
                "src/main/resources/haarcascade_frontalface_default.xml"
        );

        Mat frame = new Mat();
        Mat gray = new Mat();

        int count = 0;

        while (count < 100) {

            cam.read(frame);
            if (frame.empty()) continue;

            cvtColor(frame, gray, COLOR_BGR2GRAY);

            RectVector faces = new RectVector();
            detector.detectMultiScale(gray, faces);

            if (faces.size() > 0) {

                Rect rect = faces.get(0);
                Mat face = new Mat(gray, rect);

                resize(face, face, new Size(200, 200));

                String path = basePath + userId + "/" + count + ".jpg";

                imwrite(path, face);

                System.out.println("Captured: " + count);

                count++;
            }
        }

        cam.release();

        System.out.println("✅ Dataset Created");
    }
}