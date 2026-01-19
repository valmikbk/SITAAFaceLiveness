package com.anthrasync.sitaafaceliveness.camera

import androidx.camera.core.ImageProxy

object LightingAnalyzer {
    fun score(image: ImageProxy) = 0.7f
}

object BlurAnalyzer {
    fun score(image: ImageProxy) = 0.3f
}

object OcclusionAnalyzer {
    fun score(image: ImageProxy) = 0.2f
}

object TextureAnalyzer {
    fun score(buffer: FrameBuffer) = 0.75f
}

object MotionAnalyzer {
    fun score(buffer: FrameBuffer) = 0.7f
}

object ReflectanceAnalyzer {
    fun score(buffer: FrameBuffer) = 0.65f
}
