package face;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_objdetect.CascadeClassifier;

import static org.bytedeco.opencv.global.opencv_imgproc.*;

public class FaceDetector {

    public static Mat detectFace(Mat frame) {

        CascadeClassifier faceDetector =
                new CascadeClassifier("src/face/haarcascade_frontalface_default.xml");

        RectVector faces = new RectVector();

        faceDetector.detectMultiScale(frame, faces);

        for (int i = 0; i < faces.size(); i++) {

            Rect rect = faces.get(i);

            rectangle(frame,
                    new Point(rect.x(), rect.y()),
                    new Point(rect.x() + rect.width(), rect.y() + rect.height()),
                    Scalar.GREEN
            );
        }

        return frame;
    }
}