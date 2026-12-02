package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.R
import com.nyp.scaffoldingapp.ui.user.UiState
import com.nyp.scaffoldingapp.ui.user.UserViewModel


/**
 * Pages 1 to 3 are placeholders. They exist so the navigation bar has
 * somewhere to go.
 *
 * Replace them. The rubric asks for four sections, each doing a DIFFERENT
 * job — four labels is one section, four times.
 */
@Composable
fun Page1(userViewModel: UserViewModel = viewModel()) {
    val state by userViewModel.state.collectAsState()
    val BRS_Font = FontFamily(
        Font(R.font.brs)
    )
    Column(
        modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(
            colors = listOf(Color.Red, Color.Green)
            )),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(124.dp))
        when (state) {
            is UiState.Ready -> {
                val user = (state as UiState.Ready).user
                Text("Welcome " + user.name, fontFamily = BRS_Font, style = MaterialTheme.typography.bodyLarge)
            }
            is UiState.Loading -> {
                Text(
                    "Guest Account",
                    fontFamily = BRS_Font,
                    fontSize = 32.sp,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Black
                )
            }

            is UiState.Failed -> {
                Text(
                    "Guest Account",
                    fontFamily = BRS_Font,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black
                )
            }
        }

    }
}
