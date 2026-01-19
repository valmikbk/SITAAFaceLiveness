package com.anthrasync.sitaafaceliveness.camera

import androidx.camera.core.ImageProxy

object FramePreprocessor {

    fun preprocess(image: ImageProxy): FrameData {
        return FrameData(
            lightingScore = LightingAnalyzer.score(image),
            blurScore = BlurAnalyzer.score(image),
            occlusionScore = OcclusionAnalyzer.score(image)
        )
    }
}
