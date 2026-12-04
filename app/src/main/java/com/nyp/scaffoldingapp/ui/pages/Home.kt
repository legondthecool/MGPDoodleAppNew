package com.nyp.scaffoldingapp.ui.pages

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.R
import com.nyp.scaffoldingapp.ui.user.UiState
import com.nyp.scaffoldingapp.ui.user.UserViewModel
import java.net.SocketTimeoutException

@Composable
fun Page1(
    userViewModel: UserViewModel = viewModel(),
    selectedFont: String,
    navigateToCanvas: () -> Unit
) {
    val state by userViewModel.state.collectAsState()
    val expanded = rememberSaveable { mutableStateOf(false) }
    val BRS_Font = getAppFont(selectedFont)
    Column (
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(88.dp))
            Box(
                modifier = Modifier.background(color = Color.White.copy(alpha = 0.5f))
                    .fillMaxWidth().height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                when (state) {
                    is UiState.Idle -> {
                        Text(
                            "Guest Account",
                            fontFamily = BRS_Font,
                            fontSize = 24.sp,
                        )
                    }

                    is UiState.Ready -> {
                        val user = (state as UiState.Ready).user
                        Text(
                            "Welcome " + user.name,
                            fontFamily = BRS_Font,
                            style = MaterialTheme.typography.bodyLarge
                        )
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
                        )
                    }
                }
            }
            Image(
                painter = painterResource(id = R.drawable.colorpencil),
                contentDescription = "Painting",
                contentScale = ContentScale.Fit
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = RectangleShape)
                    .background(Color.LightGray.copy(alpha = 0.5f))
                    .clickable { expanded.value = !expanded.value }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.Top
                ) {
                    Text(
                        "About",
                        modifier = Modifier.padding(12.dp),
                        textDecoration = TextDecoration.Underline,
                        fontFamily = BRS_Font,
                        fontSize = 36.sp,
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(
                        "Doodle is a simple sketching app for quick ideas and drawings. Pick a canvas and draw with your finger or stylus, switching between pen and eraser as you go. Your sketches are saved on your device, ready when you come back.",
                        modifier = Modifier.padding(12.dp),
                        fontFamily = BRS_Font,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    openURL("https://www.sketchbook.com/apps", "Official website", selectedFont)
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Button(
                            onClick = {
                                navigateToCanvas()
                            },
                            modifier = Modifier.width(250.dp).border(
                                width = 5.dp,
                                color = Color.Blue,
                                shape = RoundedCornerShape(24.dp)
                            ),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Cyan.copy(
                                    alpha = 0.35f
                                )
                            ),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text(
                                text = "Start drawing",
                                modifier = Modifier.padding(all = 10.dp),
                                color = Color.Blue,
                                fontSize = 24.sp,
                                fontFamily = BRS_Font,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color.Cyan.copy(alpha = 1f))
                            .border(2.dp, Color.Cyan, RoundedCornerShape(24.dp))
                            .padding(16.dp)
                    ) {
                        Text(
                            "Privacy and Policy: ",
                            modifier = Modifier.padding(all = 10.dp),
                            color  = Color.Black,
                            fontSize = 24.sp,
                            fontFamily = BRS_Font
                        )
                        Text(
                            "Doodle is a doodling and sketching app. This policy explains what happens to the drawings you make on our canvases, what we store, and what we do not.",
                            modifier = Modifier.padding(all = 10.dp),
                            color  = Color.Black,
                            fontSize = 12.sp,
                            fontFamily = BRS_Font
                        )
                        Text(
                            "We do not collect your name, email, location, contacts, photos, or any device identifier.",
                            modifier = Modifier.padding(all = 10.dp),
                            color  = Color.Black,
                            fontSize = 12.sp,
                            fontFamily = BRS_Font
                        )
                        Text(
                            "Your canvases are stored locally on your device. They are not uploaded to a server and are not visible to us or to anyone else.",
                            modifier = Modifier.padding(all = 10.dp),
                            color  = Color.Black,
                            fontSize = 12.sp,
                            fontFamily = BRS_Font
                        )
                        Text(
                            "We do not sell, rent or share your data. There is no third party receiving it, because nothing leaves your device.",
                            modifier = Modifier.padding(all = 10.dp),
                            color  = Color.Black,
                            fontSize = 12.sp,
                            fontFamily = BRS_Font
                        )
                        Text(
                            "Doodle requests only the permissions it needs to draw.",
                            modifier = Modifier.padding(all = 10.dp),
                            color  = Color.Black,
                            fontSize = 12.sp,
                            fontFamily = BRS_Font
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            HyperlinkText("https://www.sketchbook.com/apps", "Doodle", selectedFont)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HyperlinkText(link : String, linkText : String, selectedFont : String) {
    val context = LocalContext.current
    val BRS_Font = getAppFont(selectedFont)
    val annotatedString = buildAnnotatedString {
        append(" ")
        pushStringAnnotation(
            tag = "URL",
            annotation = link
        )
        withStyle(
            style = SpanStyle(
                fontFamily = BRS_Font,
                color = Color.Blue,
                fontSize = 24.sp,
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
                    try {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(annotation.item)
                        )
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        context.startActivity(intent)
                    } catch (e: SocketTimeoutException) {
                        Log.e("URL", "Failed to open URL", e)
                    }
                }
        }
    )
}

@Composable
fun openURL(URLName : String, ClickableText : String, selectedFont : String) {
    val ctx = LocalContext.current
    val BRS_Font = getAppFont(selectedFont)
    Button(
        onClick = {
            try {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(URLName)
                )
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                ctx.startActivity(intent)
            } catch (e: SocketTimeoutException) {
                Log.e("URL", "Failed to open URL", e)
            } catch (e: Exception) {
                throw e
            }
        },
        modifier = Modifier.width(500.dp),
        shape = RectangleShape,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray.copy(alpha = 0f))


    ) {
        Box (
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.arrow),
                contentDescription = null,
                modifier = Modifier
                    .width(150.dp)
                    .height(60.dp),
                contentScale = ContentScale.Crop
            )
        }
        Text(
            text = ClickableText,
            modifier = Modifier.padding(all = 10.dp),
            color = Color.White,
            fontSize = 24.sp,
            fontFamily = BRS_Font
        )

        Image(
            modifier = Modifier.size(36.dp),
            painter = painterResource(id = R.drawable.sketch),
            contentDescription = "Sketch",
        )
    }

}