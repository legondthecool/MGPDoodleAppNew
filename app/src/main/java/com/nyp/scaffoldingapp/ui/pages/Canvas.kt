package com.nyp.scaffoldingapp.ui.pages

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BatteryFull
import androidx.compose.material.icons.filled.ImagesearchRoller
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.canvas.CanvasData
import com.nyp.scaffoldingapp.canvas.CanvasViewModel

@Composable

fun Page3(selectedFont: String,  viewModel: CanvasViewModel = viewModel()) {
    var selectedCanvas by rememberSaveable { mutableStateOf<Int?>(null) }
    val canvasCount = viewModel.canvases
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.Blue, Color.Magenta)
                )
            )
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(100.dp))
        if (selectedCanvas == null) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                canvasCount.forEach { canvases ->

                    Canvas(
                        modifier = Modifier
                            .padding(start = 18.dp)
                            .size(100.dp)
                            .background(Color.White)
                            .clickable {
                                selectedCanvas = canvases.id
                            }

                    ) {
                    }
                }
        Button(
            onClick = {
                viewModel.addCanvas()
            },
            modifier = Modifier
                .padding(start = 18.dp)
                .size(100.dp),
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Gray.copy(alpha = 0.5f)
            )

        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = " ",
                modifier = Modifier.size(32.dp)
            )
        }
        } } else {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val currentCanvas = canvasCount.firstOrNull { it.id == selectedCanvas }
                CanvasEditor(
                    canvasId = currentCanvas,
                    onBack = { selectedCanvas = null },
                    selectedFont = selectedFont
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }

}

@Composable
fun CanvasEditor(
    canvasId: CanvasData?,
    onBack: () -> Unit,
    selectedFont: String,
    viewModel: CanvasViewModel = viewModel()
) {
    val BRS_Font = getAppFont(selectedFont)
    var eraserMode by rememberSaveable { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        BackHandler { onBack() }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(
                onClick = onBack
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Text(
                    "Back",
                    fontFamily = BRS_Font
                )
            }
            Spacer(modifier = Modifier.width(25.dp))
            Text(
                text = "Canvas ${canvasId?.id?.plus(1)}",
                fontSize = 24.sp,
                fontFamily = BRS_Font,
                color = Color.White
            )
            Spacer(modifier = Modifier.width(25.dp))
            Button(
                onClick = {
                    eraserMode = !eraserMode
                }
            ) {
                if (eraserMode) {
                    Icon(
                        imageVector = Icons.Default.ImagesearchRoller,
                        contentDescription = null
                    )
                    Text(
                        "Pen",
                        fontFamily = BRS_Font
                    )
                }
                else{
                    Icon(
                        imageVector = Icons.Default.BatteryFull,
                        contentDescription = null
                    )
                    Text(
                        "Erase",
                        fontFamily = BRS_Font
                    )
                }
            }
        }
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(500.dp)
                .background(Color.White)
                .clipToBounds()
                .pointerInput(canvasId?.id) {
                    detectDragGestures { change, _ ->
                        val widthPx = size.width
                        val heightPx = size.height
                        val clamped = Offset(
                            x = change.position.x.coerceIn(0f, widthPx.toFloat()),
                            y = change.position.y.coerceIn(0f, heightPx.toFloat())
                        )
                        if (!eraserMode) {
                            viewModel.addPoint(canvasId!!.id, clamped)
                        } else {
                            viewModel.erasePoints(canvasId!!.id, clamped)
                        }
                    }
                }
        ) {
            canvasId?.points?.forEach { point ->
                drawCircle(
                    color = Color.Black,
                    radius = 10f, // brush size
                    center = point
                )
            }
        }
    }
}