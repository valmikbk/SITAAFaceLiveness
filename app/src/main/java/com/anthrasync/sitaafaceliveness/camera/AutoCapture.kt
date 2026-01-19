package com.anthrasync.sitaafaceliveness.camera

import android.content.*
import android.os.Build
import android.provider.MediaStore
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.core.content.ContextCompat

object AutoCapture {

    fun capture(context: Context) {

        val capture = CameraCaptureHolder.imageCapture ?: return

        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "face_${System.currentTimeMillis()}")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            if (Build.VERSION.SDK_INT >= 29) {
                put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/SITAAFaceLiveness")
            }
        }

        val options = ImageCapture.OutputFileOptions.Builder(
            context.contentResolver,
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            values
        ).build()

        capture.takePicture(
            options,
            ContextCompat.getMainExecutor(context),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(r: ImageCapture.OutputFileResults) {}
                override fun onError(e: ImageCaptureException) {}
            }
        )
    }
}
