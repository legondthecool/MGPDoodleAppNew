package com.nyp.scaffoldingapp.canvas

import androidx.compose.ui.geometry.Offset

data class CanvasData(
    val id: Int,
    val points: List<Offset> = emptyList()
)