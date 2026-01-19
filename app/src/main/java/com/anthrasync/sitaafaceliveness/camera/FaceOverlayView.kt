package com.anthrasync.sitaafaceliveness.camera

import android.content.Context
import android.graphics.*
import android.view.View
import kotlin.math.roundToInt

class FaceOverlayView(context: Context) : View(context) {

    private var currentRect: RectF? = null
    private var targetRect: RectF? = null

    private var color: Int = Color.GREEN

    private val paint = Paint().apply {
        style = Paint.Style.STROKE
        strokeWidth = 6f
        isAntiAlias = true
    }

    // 🔥 Smoothing factor (lower = smoother)
    private val alpha = 0.15f

    fun updateRoi(rect: Rect) {
        targetRect = RectF(rect)

        if (currentRect == null) {
            currentRect = RectF(targetRect)
        }

        invalidate()
    }

    fun setLive() {
        color = Color.GREEN
        invalidate()
    }

    fun setSpoof() {
        color = Color.RED
        invalidate()
    }

    fun clear() {
        currentRect = null
        targetRect = null
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val cur = currentRect
        val tgt = targetRect

        if (cur != null && tgt != null) {

            // 🔥 Exponential smoothing
            cur.left += alpha * (tgt.left - cur.left)
            cur.top += alpha * (tgt.top - cur.top)
            cur.right += alpha * (tgt.right - cur.right)
            cur.bottom += alpha * (tgt.bottom - cur.bottom)

            paint.color = color
            canvas.drawRect(cur, paint)

            // Continue animating until close enough
            if (!cur.isCloseTo(tgt)) {
                postInvalidateOnAnimation()
            }
        }
    }

    private fun RectF.isCloseTo(other: RectF): Boolean {
        return kotlin.math.abs(left - other.left) < 1 &&
                kotlin.math.abs(top - other.top) < 1 &&
                kotlin.math.abs(right - other.right) < 1 &&
                kotlin.math.abs(bottom - other.bottom) < 1
    }
}
