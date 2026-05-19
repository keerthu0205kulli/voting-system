package face;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_face.*;

import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.DoublePointer;

public class FaceRecognizerService {

    public static class Result {
        public int label;
        public double confidence;
    }

    public static Result recognize() {

        Result r = new Result();

        try {
            LBPHFaceRecognizer recognizer =
                    LBPHFaceRecognizer.create(1,8,8,8,100);

            recognizer.read("model.xml");

            Mat face = FaceCapture.captureFaceOnly();

            if (face == null) {
                r.label = -1;
                return r;
            }

            IntPointer label = new IntPointer(1);
            DoublePointer confidence = new DoublePointer(1);

            recognizer.predict(face, label, confidence);

            r.label = label.get(0);
            r.confidence = confidence.get(0);

            System.out.println("Detected User: " + r.label +
                    " Confidence: " + r.confidence);

        } catch (Exception e) {
            r.label = -1;
        }

        return r;
    }
}