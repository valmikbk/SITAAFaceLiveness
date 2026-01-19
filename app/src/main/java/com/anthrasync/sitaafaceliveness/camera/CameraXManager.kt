package com.anthrasync.sitaafaceliveness.camera

import android.content.Context
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class CameraXManager(
    private val context: Context,
    private val lifecycleOwner: LifecycleOwner,
    private val livenessProcessor: LivenessProcessor
) {

    private val analysisExecutor: ExecutorService =
        Executors.newSingleThreadExecutor()

    private val faceDetectorHelper =
        FaceDetectorHelper { face, imageProxy ->

            if (face != null) {
                livenessProcessor.process(imageProxy, face)
            } else {
                // 🔄 Reset when face disappears
                livenessProcessor.reset()
                imageProxy.close()
            }
        }

    fun start(previewView: PreviewView) {

        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)

        cameraProviderFuture.addListener({

            val cameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder()
                .build()
                .apply {
                    setSurfaceProvider(previewView.surfaceProvider)
                }

            val analysis = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_YUV_420_888)
                .build()

            analysis.setAnalyzer(analysisExecutor) { imageProxy ->
                faceDetectorHelper.process(imageProxy)
            }

            cameraProvider.unbindAll()

            cameraProvider.bindToLifecycle(
                lifecycleOwner,
                CameraSelector.DEFAULT_FRONT_CAMERA,
                preview,
                analysis
            )

        }, ContextCompat.getMainExecutor(context))
    }

    fun stop() {
        analysisExecutor.shutdown()
    }
}
