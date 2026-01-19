package com.anthrasync.sitaafaceliveness.camera

object PassiveLivenessEngine {

    fun evaluate(buffer: FrameBuffer): Float {
        val t = TextureAnalyzer.score(buffer)
        val m = MotionAnalyzer.score(buffer)
        val r = ReflectanceAnalyzer.score(buffer)

        return (t * 0.4f + m * 0.35f + r * 0.25f)
    }
}
