package com.nyp.scaffoldingapp.canvas

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.lifecycle.ViewModel

class CanvasViewModel : ViewModel() {

    var canvases by mutableStateOf(listOf<CanvasData>())
        private set
    fun addCanvas() {
        canvases = canvases + CanvasData(
            id = canvases.size
        )
    }

    fun addPoint(
        canvasId: Int,
        point: Offset
    ) {
        canvases = canvases.map { canvas ->

            if (canvas.id == canvasId) {
                canvas.copy(
                    points = canvas.points + point
                )
            } else {
                canvas
            }
        }
    }
}