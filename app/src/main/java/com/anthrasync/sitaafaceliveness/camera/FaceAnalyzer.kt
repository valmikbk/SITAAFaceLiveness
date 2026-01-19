package com.anthrasync.sitaafaceliveness.camera

import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.*

@OptIn(ExperimentalGetImage::class) // ✅ CLASS-LEVEL OPT-IN
class FaceAnalyzer(
    private val livenessProcessor: LivenessProcessor
) : ImageAnalysis.Analyzer {

    private val detector: FaceDetector = FaceDetection.getClient(
        FaceDetectorOptions.Builder()
            .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_FAST)
            .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_ALL)
            .setMinFaceSize(0.15f)
            .build()
    )

    override fun analyze(imageProxy: ImageProxy) {

        val mediaImage = imageProxy.image ?: run {
            imageProxy.close()
            return
        }

        val inputImage = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )

        detector.process(inputImage)
            .addOnSuccessListener { faces: List<Face> ->
                if (faces.isNotEmpty()) {
                    livenessProcessor.process(imageProxy, faces[0])
                } else {
                    livenessProcessor.reset()
                    imageProxy.close()
                }
            }
            .addOnFailureListener {
                imageProxy.close()
            }
    }
}
