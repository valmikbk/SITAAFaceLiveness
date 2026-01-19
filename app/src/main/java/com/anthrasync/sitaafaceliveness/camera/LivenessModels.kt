package com.anthrasync.sitaafaceliveness.camera

data class FrameData(
    val lightingScore: Float,
    val blurScore: Float,
    val occlusionScore: Float
)

class FrameBuffer {
    private val frames = ArrayDeque<FrameData>()

    fun add(frame: FrameData) {
        frames.addLast(frame)
        if (frames.size > 25) frames.removeFirst()
    }

    fun all(): List<FrameData> = frames.toList()
}
