package com.nyp.scaffoldingapp.ui.pages

import android.R.attr.tint
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.nyp.scaffoldingapp.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.sp

@Composable
fun CanvaFunction(ID : Int, onClick: () -> Unit) {

}

@Composable

fun Page3(selectedFont: String) {
    var canvasCount by rememberSaveable { mutableStateOf(0) }
    var selectedCanvas by rememberSaveable { mutableStateOf<Int?>(null) }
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
            repeat(canvasCount) { index ->
                Canvas(
                    modifier = Modifier
                        .padding(start = 18.dp)
                        .size(100.dp)
                        .background(Color.White)
                        .clickable {
                            selectedCanvas = index
                        }
                ) {
                }
            }
        Button(
            onClick = {
                canvasCount++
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
                CanvasEditor(
                    canvasId = selectedCanvas!!,
                    onBack = { selectedCanvas = null },
                    selectedFont = selectedFont
                )
            }
        }

    }

}

@Composable
fun CanvasEditor(
    canvasId: Int,
    onBack: () -> Unit,
    selectedFont: String
) {
    val BRS_Font = getAppFont(selectedFont)
    var points by rememberSaveable {
        mutableStateOf(listOf<Offset>())
    }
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

            Spacer(
                modifier = Modifier.width(24.dp)
            )

            Text(
                text = "Canvas ${canvasId + 1}",
                fontSize = 24.sp,
                fontFamily = BRS_Font,
                color = Color.White
            )
        }
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(500.dp)
                .background(Color.White)
                .pointerInput(Unit) {
                    detectDragGestures { change, _ ->
                        points = points + change.position
                    }
                }
        ) {
            points.forEach { point ->
                drawCircle(
                    color = Color.Black,
                    radius = 5f,
                    center = point
                )
            }
        }
    }
}