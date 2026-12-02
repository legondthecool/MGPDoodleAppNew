package com.nyp.scaffoldingapp.ui.pages

import android.R.attr.tint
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

@Composable
fun Page3(modifier: Modifier = Modifier) = Placeholder2("Canvas selector", modifier)

fun CanvaFunction(ID : Int, onClick: () -> Unit) {

}

@Composable

private fun Placeholder2(label: String, modifier: Modifier = Modifier) {
    val BRS_Font = FontFamily(Font(R.font.brs))
    var canvasCount by remember { mutableStateOf(0) }
    val scrollState = rememberScrollState()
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
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            repeat(canvasCount) {
                Canvas(
                    modifier = Modifier
                        .padding(start = 18.dp)
                        .size(100.dp)
                        .background(Color.White)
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
        }
    }

}