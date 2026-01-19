package com.anthrasync.sitaafaceliveness.camera

object QualityAssessor {

    fun isAcceptable(frame: FrameData): Boolean {
        return frame.lightingScore > 0.4f &&
                frame.blurScore < 0.5f &&
                frame.occlusionScore < 0.5f
    }
}
