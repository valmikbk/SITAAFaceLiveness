package com.anthrasync.sitaafaceliveness.camera

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class FaceRoiOverlay @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private var roi: Rect? = null

    private val paint = Paint().apply {
        color = Color.GREEN
        strokeWidth = 6f
        style = Paint.Style.STROKE
        isAntiAlias = true
    }

    fun updateRoi(rect: Rect) {
        roi = rect
        invalidate()
    }

    fun clear() {
        roi = null
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        roi?.let { canvas.drawRect(it, paint) }
    }
}
