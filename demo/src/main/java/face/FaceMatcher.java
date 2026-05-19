package face;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_face.LBPHFaceRecognizer;

import static org.bytedeco.opencv.global.opencv_imgcodecs.*;
import static org.bytedeco.opencv.global.opencv_imgproc.*;

import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.DoublePointer;

import java.io.File;
import java.io.FileOutputStream;

public class FaceMatcher {

    public static boolean compareFaces(byte[] storedFace, byte[] capturedFace) {

        try {
            // 🔍 DEBUG
            System.out.println("Stored bytes: " + (storedFace != null ? storedFace.length : 0));
            System.out.println("Captured bytes: " + (capturedFace != null ? capturedFace.length : 0));

            if (storedFace == null || capturedFace == null) return false;

            // Save temp files
            File f1 = new File("temp1.jpg");
            File f2 = new File("temp2.jpg");

            FileOutputStream fos1 = new FileOutputStream(f1);
            fos1.write(storedFace);
            fos1.close();

            FileOutputStream fos2 = new FileOutputStream(f2);
            fos2.write(capturedFace);
            fos2.close();

            Mat img1 = imread("temp1.jpg", 0);
            Mat img2 = imread("temp2.jpg", 0);

            // 🚨 CRITICAL FIX
            if (img1.empty() || img2.empty()) {
                System.out.println("❌ Image loading failed");
                if (img1.empty()) System.out.println("img1 EMPTY");
                if (img2.empty()) System.out.println("img2 EMPTY");
                return false;
            }

            resize(img1, img1, new Size(200, 200));
            resize(img2, img2, new Size(200, 200));

            equalizeHist(img1, img1);
            equalizeHist(img2, img2);

            MatVector images = new MatVector(1);
            images.put(0, img1);

            Mat labels = new Mat(1, 1, org.bytedeco.opencv.global.opencv_core.CV_32SC1);
            labels.ptr(0).putInt(1);

            LBPHFaceRecognizer model = LBPHFaceRecognizer.create(1,8,8,8,100);
            model.train(images, labels);

            IntPointer label = new IntPointer(1);
            DoublePointer confidence = new DoublePointer(1);

            model.predict(img2, label, confidence);

            System.out.println("Confidence: " + confidence.get(0));

            return confidence.get(0) < 50;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}