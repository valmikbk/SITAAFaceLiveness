package com.anthrasync.sitaafaceliveness.camera

import android.content.Context
import android.graphics.Rect
import android.os.SystemClock
import androidx.camera.core.ImageProxy
import com.anthrasync.sitaafaceliveness.camera.util.ImageSaver
import com.anthrasync.sitaafaceliveness.camera.util.toBitmap
import com.anthrasync.sitaafaceliveness.liveness.BlinkDetector
import com.google.mlkit.vision.face.Face
import kotlin.math.abs
import com.anthrasync.sitaafaceliveness.camera.util.rotate
import com.anthrasync.sitaafaceliveness.camera.util.fixOrientation



class LivenessProcessor(
    private val context: Context,
    private val onPass: () -> Unit,
    private val onFail: () -> Unit,
    private val onFaceBounds: (Rect, ImageProxy) -> Unit
) {

    private val blinkDetector = BlinkDetector()

    private var yawMoved = false
    private var pitchMoved = false
    private var depthChanged = false
    private var decided = false

    private var lastFaceArea = 0
    private var startTime = 0L

    private val MAX_WAIT_TIME = 5000L

    private var onImageSaved: ((String) -> Unit)? = null

    fun setOnImageSaved(callback: (String) -> Unit) {
        onImageSaved = callback
    }

    fun process(image: ImageProxy, face: Face) {

        if (decided) {
            image.close()
            return
        }

        if (startTime == 0L) startTime = SystemClock.elapsedRealtime()

        onFaceBounds(face.boundingBox, image)

        if (abs(face.headEulerAngleY) > 6f) yawMoved = true
        if (abs(face.headEulerAngleX) > 6f) pitchMoved = true

        val blinked = blinkDetector.update(face)

        val area = face.boundingBox.width() * face.boundingBox.height()
        if (lastFaceArea != 0 && abs(area - lastFaceArea) > lastFaceArea * 0.10f) {
            depthChanged = true
        }
        lastFaceArea = area

        val elapsed = SystemClock.elapsedRealtime() - startTime

        // ❌ FAIL
        if (elapsed > MAX_WAIT_TIME) {
            decided = true
            captureAndSave(image)
            onFail()
            image.close()
            return
        }

        // ✅ PASS
        if (yawMoved && pitchMoved && blinked && depthChanged) {
            decided = true
            captureAndSave(image)
            onPass()
            image.close()
            return
        }

        image.close()
    }

    // 🔥 SINGLE SOURCE OF TRUTH
    private fun captureAndSave(image: ImageProxy) {
        val rotation = image.imageInfo.rotationDegrees

        val bitmap = image
            .toBitmap()
            .fixOrientation(
                rotationDegrees = rotation,
                isFrontCamera = true
            )

        val imageUri = ImageSaver.saveBitmapToGallery(context, bitmap)
        onImageSaved?.invoke(imageUri)
    }

    fun reset() {
        yawMoved = false
        pitchMoved = false
        depthChanged = false
        decided = false
        lastFaceArea = 0
        startTime = 0L
        blinkDetector.reset()
    }
}

