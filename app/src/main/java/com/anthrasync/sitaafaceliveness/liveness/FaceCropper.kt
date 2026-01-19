package com.anthrasync.sitaafaceliveness.liveness

import android.graphics.Bitmap
import android.graphics.Rect

object FaceCropper {

    fun crop(bitmap: Bitmap, rect: Rect): Bitmap {
        return Bitmap.createBitmap(
            bitmap,
            rect.left.coerceAtLeast(0),
            rect.top.coerceAtLeast(0),
            rect.width().coerceAtMost(bitmap.width),
            rect.height().coerceAtMost(bitmap.height)
        )
    }
}
