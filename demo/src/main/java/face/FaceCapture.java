package face;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_videoio.VideoCapture;
import org.bytedeco.opencv.opencv_objdetect.CascadeClassifier;

import static org.bytedeco.opencv.global.opencv_imgproc.*;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class FaceCapture {

    private static final String CASCADE_PATH =
            "src/main/resources/haarcascade_frontalface_default.xml";

    // 🔥 UI PREVIEW METHOD (FIXED)
    public static void captureWithPreview(JLabel label) {

        VideoCapture cam = new VideoCapture(0);
        CascadeClassifier detector = new CascadeClassifier(CASCADE_PATH);

        Mat frame = new Mat();
        Mat gray = new Mat();

        if (!cam.isOpened()) {
            System.out.println("❌ Camera not opened");
            return;
        }

        cam.read(frame);

        if (frame.empty()) {
            cam.release();
            return;
        }

        cvtColor(frame, gray, COLOR_BGR2GRAY);

        RectVector faces = new RectVector();
        detector.detectMultiScale(gray, faces);

        if (faces.size() > 0) {

            Rect rect = faces.get(0);

            rectangle(frame,
    new org.bytedeco.opencv.opencv_core.Point(rect.x(), rect.y()),
    new org.bytedeco.opencv.opencv_core.Point(rect.x() + rect.width(), rect.y() + rect.height()),
    Scalar.GREEN
);
        }

        BufferedImage img = matToBufferedImage(frame);
        Image scaled = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);

        label.setIcon(new ImageIcon(scaled));

        cam.release();
    }

    // 🔥 FACE FOR RECOGNITION (IMPORTANT)
    public static Mat captureFaceOnly() {

        VideoCapture cam = new VideoCapture(0);
        CascadeClassifier detector = new CascadeClassifier(CASCADE_PATH);

        Mat frame = new Mat();
        Mat gray = new Mat();

        if (!cam.isOpened()) return null;

        cam.read(frame);

        if (frame.empty()) {
            cam.release();
            return null;
        }

        cvtColor(frame, gray, COLOR_BGR2GRAY);

        RectVector faces = new RectVector();
        detector.detectMultiScale(gray, faces);

        if (faces.size() == 0) {
            cam.release();
            return null;
        }

        Rect rect = faces.get(0);
        Mat face = new Mat(gray, rect);

        resize(face, face, new Size(200, 200));

        cam.release();

        return face;
    }

    // 🔧 MAT → IMAGE
    private static BufferedImage matToBufferedImage(Mat matrix) {

        int type = BufferedImage.TYPE_3BYTE_BGR;

        int bufferSize = matrix.channels() * matrix.cols() * matrix.rows();
        byte[] b = new byte[bufferSize];

        matrix.data().get(b);

        BufferedImage image = new BufferedImage(
                matrix.cols(), matrix.rows(), type);

        image.getRaster().setDataElements(
                0, 0, matrix.cols(), matrix.rows(), b);

        return image;
    }
}