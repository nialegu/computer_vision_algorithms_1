package com.example.lab_1

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import com.google.mlkit.vision.face.Face

class FaceOverlayView(context: Context, attrs: AttributeSet?) :
    View(context, attrs) {

    private val boxPaint = Paint().apply {
        color = Color.GREEN
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    private val textPaint = Paint().apply {
        color = Color.GREEN
        textSize = 48f
    }

    private var faces: List<Face> = emptyList()
    private var imageWidth = 0
    private var imageHeight = 0

    fun setFaces(faces: List<Face>, imgWidth: Int, imgHeight: Int) {
        this.faces = faces
        this.imageWidth = imgWidth
        this.imageHeight = imgHeight
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (imageWidth == 0 || imageHeight == 0) return

        val viewWidth = width.toFloat()
        val viewHeight = height.toFloat()

        val scale = minOf(viewWidth / imageWidth, viewHeight / imageHeight)

        val scaledWidth = imageWidth * scale
        val scaledHeight = imageHeight * scale

        val dx = (viewWidth - scaledWidth) / 2
        val dy = (viewHeight - scaledHeight) / 2

        for ((index, face) in faces.withIndex()) {
            val rect = face.boundingBox

            val left = rect.left * scale + dx
            val top = rect.top * scale + dy
            val right = rect.right * scale + dx
            val bottom = rect.bottom * scale + dy

            canvas.drawRect(left, top, right, bottom, boxPaint)
            canvas.drawText("${index + 1}", left, top - 10, textPaint)
        }
    }
}