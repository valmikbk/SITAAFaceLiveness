package com.anthrasync.sitaafaceliveness.camera.util

import android.graphics.Bitmap
import android.graphics.Matrix

/**
 * Fixes rotation + mirroring for CameraX ImageProxy bitmaps
 */
fun Bitmap.fixOrientation(
    rotationDegrees: Int,
    isFrontCamera: Boolean
): Bitmap {

    if (rotationDegrees == 0 && !isFrontCamera) {
        return this
    }

    val matrix = Matrix()

    if (rotationDegrees != 0) {
        matrix.postRotate(rotationDegrees.toFloat())
    }

    if (isFrontCamera) {
        // Mirror horizontally for front camera
        matrix.postScale(-1f, 1f)
    }

    return Bitmap.createBitmap(
        this,
        0,
        0,
        width,
        height,
        matrix,
        true
    )
}
