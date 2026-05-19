package face;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_face.*;

import java.io.File;
import java.util.*;

import static org.bytedeco.opencv.global.opencv_imgcodecs.*;

public class FaceTrainer {

    public static void trainModel() {

        File datasetDir = new File(System.getProperty("user.dir") + "/dataset");

        File[] userDirs = datasetDir.listFiles();

        List<Mat> images = new ArrayList<>();
        List<Integer> labels = new ArrayList<>();

        for (File userDir : userDirs) {

            int label = Integer.parseInt(userDir.getName());

            for (File img : userDir.listFiles()) {

                Mat image = imread(img.getAbsolutePath(), 0);

                if (!image.empty()) {
                    images.add(image);
                    labels.add(label);
                }
            }
        }

        MatVector matVector = new MatVector(images.size());
        Mat labelMat = new Mat(images.size(), 1, org.bytedeco.opencv.global.opencv_core.CV_32SC1);

        for (int i = 0; i < images.size(); i++) {
            matVector.put(i, images.get(i));
            labelMat.ptr(i).putInt(labels.get(i));
        }

        LBPHFaceRecognizer recognizer =
        LBPHFaceRecognizer.create(1,8,8,8,100);

        recognizer.train(matVector, labelMat);
        recognizer.save("model.xml");

        System.out.println("✅ Model Trained");
    }
}