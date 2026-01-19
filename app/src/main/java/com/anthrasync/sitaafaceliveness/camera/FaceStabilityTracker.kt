package com.anthrasync.sitaafaceliveness.camera

class FaceStabilityTracker {

    private var stableSince: Long? = null
    private val requiredMillis = 1500L

    fun update(facePresent: Boolean): Boolean {
        if (!facePresent) {
            stableSince = null
            return false
        }

        if (stableSince == null) {
            stableSince = System.currentTimeMillis()
        }

        return System.currentTimeMillis() - stableSince!! >= requiredMillis
    }

    fun reset() {
        stableSince = null
    }
}
