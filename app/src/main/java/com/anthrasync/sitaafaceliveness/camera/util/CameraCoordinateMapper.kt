package com.anthrasync.sitaafaceliveness.camera.util

import android.graphics.Rect

object CameraCoordinateMapper {

    fun mapRectToView(
        rect: Rect,
        imageWidth: Int,
        imageHeight: Int,
        viewWidth: Int,
        viewHeight: Int
    ): Rect {

        val scaleX = viewWidth.toFloat() / imageHeight
        val scaleY = viewHeight.toFloat() / imageWidth

        return Rect(
            (rect.left * scaleX).toInt(),
            (rect.top * scaleY).toInt(),
            (rect.right * scaleX).toInt(),
            (rect.bottom * scaleY).toInt()
        )
    }
}
