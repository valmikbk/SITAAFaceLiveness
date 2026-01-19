package com.anthrasync.sitaafaceliveness.liveness

import com.google.mlkit.vision.face.Face

class BlinkDetector {

    private var eyesClosed = false
    private var blinked = false

    fun update(face: Face): Boolean {

        if (blinked) return true

        val left = face.leftEyeOpenProbability ?: return false
        val right = face.rightEyeOpenProbability ?: return false

        val eyeOpen = (left + right) / 2f

        if (!eyesClosed && eyeOpen < 0.4f) {
            eyesClosed = true
        }

        if (eyesClosed && eyeOpen > 0.6f) {
            blinked = true
        }

        return blinked
    }

    fun reset() {
        eyesClosed = false
        blinked = false
    }
}
