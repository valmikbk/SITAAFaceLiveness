package com.anthrasync.sitaafaceliveness.liveness

class ChallengeEngine {

    private var completed = false

    fun verify(
        challenge: Challenge,
        blinkCount: Int,
        yaw: Float
    ): Boolean {

        if (completed) return true

        completed = when (challenge) {
            Challenge.BLINK_ONCE -> blinkCount >= 1
            Challenge.BLINK_TWICE -> blinkCount >= 2
            Challenge.TURN_RIGHT -> yaw > 12f
            Challenge.TURN_LEFT -> yaw < -12f
        }

        return completed
    }

    fun reset() {
        completed = false
    }
}
