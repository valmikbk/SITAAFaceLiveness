package com.anthrasync.sitaafaceliveness.camera.util

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.provider.MediaStore

object ImageSaver {

    fun saveBitmapToGallery(
        context: Context,
        bitmap: Bitmap
    ): String {

        val filename = "liveness_${System.currentTimeMillis()}.jpg"

        val contentValues = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, filename)
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Liveness")
        }

        val resolver = context.contentResolver
        val uri: Uri? = resolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            contentValues
        )

        if (uri != null) {
            resolver.openOutputStream(uri)?.use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 95, out)
            }
        }

        // ✅ RETURN URI STRING (THIS FIXES YOUR ERROR)
        return uri?.toString() ?: ""
    }
}
