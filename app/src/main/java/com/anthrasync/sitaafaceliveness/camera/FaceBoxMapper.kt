package com.anthrasync.sitaafaceliveness.camera

import android.graphics.Rect
import android.graphics.RectF

object FaceBoxMapper {

    fun mapToPreview(
        faceRect: Rect,
        imageWidth: Int,
        imageHeight: Int,
        previewWidth: Int,
        previewHeight: Int,
        isFrontCamera: Boolean,
        rotationDegrees: Int
    ): RectF {

        val rotatedWidth =
            if (rotationDegrees == 90 || rotationDegrees == 270)
                imageHeight else imageWidth

        val rotatedHeight =
            if (rotationDegrees == 90 || rotationDegrees == 270)
                imageWidth else imageHeight

        val scaleX = previewWidth.toFloat() / rotatedWidth
        val scaleY = previewHeight.toFloat() / rotatedHeight

        var left = faceRect.left * scaleX
        var right = faceRect.right * scaleX
        val top = faceRect.top * scaleY
        val bottom = faceRect.bottom * scaleY

        // Mirror for front camera
        if (isFrontCamera) {
            val mirroredLeft = previewWidth - right
            val mirroredRight = previewWidth - left
            left = mirroredLeft
            right = mirroredRight
        }

        return RectF(left, top, right, bottom)
    }
}
