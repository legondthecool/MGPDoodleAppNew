package com.nyp.scaffoldingapp.ui.pages

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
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
fun Page1(userViewModel: UserViewModel = viewModel(),selectedFont: String) {
    val state by userViewModel.state.collectAsState()
    val BRS_Font = getAppFont(selectedFont)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.Red, Color.Green)
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(124.dp))
        when (state) {
            is UiState.Idle -> {
                Text(
                    "Guest Account",
                    fontFamily = BRS_Font,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black
                )
            }
            is UiState.Ready -> {
                val user = (state as UiState.Ready).user
                Text("Welcome " + user.name, fontFamily = BRS_Font, style = MaterialTheme.typography.bodyLarge)
            }
            is UiState.Loading -> {
                Text(
                    "Loading Data",
                    fontFamily = BRS_Font,
                    fontSize = 32.sp,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Black
                )
            }

            is UiState.Failed -> {
                Text(
                    "Guest Account (Cannot reach servers)",
                    fontFamily = BRS_Font,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black
                )
            }
        }

        HyperlinkText("https://www.sketchbook.com/", "Doodle App")
    }
}

@Composable
fun HyperlinkText(link : String, linkText : String) {
    val context = LocalContext.current
    val BRS_Font = FontFamily(
        Font(R.font.brs)
    )
    val annotatedString = buildAnnotatedString {
        append(" ")

        // Add hyperlink style and annotation
        pushStringAnnotation(
            tag = "URL",
            annotation = link
        )
        withStyle(
            style = SpanStyle(
                fontFamily = BRS_Font,
                color = Color.Blue,
                fontSize = 18.sp,
                textDecoration = TextDecoration.Underline
            )
        ) {
            append(linkText)
        }
        pop()
    }

    ClickableText(
        text = annotatedString,
        onClick = { offset ->

            annotatedString
                .getStringAnnotations(
                    tag = "URL",
                    start = offset,
                    end = offset
                )
                .firstOrNull()
                ?.let { annotation ->

                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(annotation.item)
                    )
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    context.startActivity(intent)
                }
        }
    )
}