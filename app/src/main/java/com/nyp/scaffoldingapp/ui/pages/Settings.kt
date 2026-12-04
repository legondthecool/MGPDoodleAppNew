package com.nyp.scaffoldingapp.ui.pages

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.nyp.scaffoldingapp.BackgroundMode
import com.nyp.scaffoldingapp.R
import com.nyp.scaffoldingapp.getAppBackground

/**
 * Pages 1 to 3 are placeholders. They exist so the navigation bar has
 * somewhere to go.
 *
 * Replace them. The rubric asks for four sections, each doing a DIFFERENT
 * job — four labels is one section, four times.
 */

@Composable
fun Page2(
    modifier: Modifier = Modifier,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    brightness: Float,
    onBrightnessChange: (Float) -> Unit,
    selectedFont: String,
    onFontChange: (String) -> Unit,
    backgroundMode: BackgroundMode,
    onBackgroundChange: (BackgroundMode) -> Unit
) {
    Settings(
        modifier = modifier,
        darkMode = darkMode,
        onDarkModeChange = onDarkModeChange,
        brightness = brightness,
        onBrightnessChange = onBrightnessChange,
        selectedFont = selectedFont,
        onFontChange = onFontChange,
        backgroundMode = backgroundMode,
        onBackgroundChange = onBackgroundChange

    )
}


@Composable
fun Settings(
    modifier: Modifier = Modifier,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    brightness: Float,
    onBrightnessChange: (Float) -> Unit,
    selectedFont: String,
    onFontChange: (String) -> Unit,
    backgroundMode: BackgroundMode,
    onBackgroundChange: (BackgroundMode) -> Unit,
) {
    val BRS_Font = getAppFont(selectedFont)
    Spacer(modifier = Modifier.height(24.dp))
    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Settings",fontFamily = BRS_Font,style = MaterialTheme.typography.headlineMedium)
    }
    Column(
        modifier.padding(40.dp)

            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.Start
    ){
        Spacer(Modifier.height(100.dp))
        BrightnessSlider(BRS_Font,brightness,onBrightnessChange)
        DarkSwitch(BRS_Font,darkMode,onDarkModeChange)
        FontSelector(BRS_Font,selectedFont,onFontChange)
        BackgroundSelector(BRS_Font,backgroundMode,
            onBackgroundChange)
    }
}
@Composable
fun BrightnessSlider(
    font: FontFamily,
    brightness: Float,
    onBrightnessChange: (Float) -> Unit) {
    val brightnessActivity = LocalContext.current as? Activity

    Column {
        Text(
            text = "Brightness: ${(brightness * 100).toInt()}%",
            fontFamily = font,
            style = MaterialTheme.typography.headlineSmall
        )

        Slider(
            value = brightness,
            onValueChange = { onBrightnessChange(it)
                brightnessActivity?.window?.let { window -> val layoutWindow = window.attributes
                    layoutWindow.screenBrightness = it
                    window.attributes = layoutWindow
                }
            }
        )
    }
}
@Composable
fun DarkSwitch(
    font: FontFamily,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit){
    Text("Dark Mode",fontFamily = font,
        style = MaterialTheme.typography.headlineSmall)
    Switch(
        checked = darkMode,
        onCheckedChange = {
            onDarkModeChange(it)
        }
    )
}
@Composable
fun FontSelector(
    font: FontFamily,
    selectedFont: String,
    onFontChange: (String) -> Unit
) {
    var expanded by rememberSaveable {
        mutableStateOf(false)
    }

    val fonts = listOf("Default(galafera)", "BRS", "Serif", "Cursive")

    Column {
        Text(
            text = "Font Style",
            fontFamily = font,
            style = MaterialTheme.typography.headlineSmall
        )

        Box {
            OutlinedButton(
                onClick = { expanded = true }
            ) {
                Text(selectedFont, fontFamily = font)
                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = "Select font"
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                shape = RoundedCornerShape(size = 24.dp)
            ) {
                fonts.forEach { fontName ->
                    DropdownMenuItem(
                        text = {
                            Text(fontName, fontFamily = font)
                        },
                        onClick = {
                            onFontChange(fontName)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}
@Composable
fun getAppFont(selectedFont: String): FontFamily {
    return when (selectedFont) {
        "BRS" -> FontFamily(Font(R.font.brs))

        "Serif" -> FontFamily.Serif

        "Cursive" -> FontFamily.Cursive

        else -> FontFamily(Font(R.font.galafera))
    }
}
@Composable
fun BackgroundSelector(
    font: FontFamily,
    backgroundMode: BackgroundMode,
    onBackgroundChange: (BackgroundMode) -> Unit
) {

    var expanded by rememberSaveable {
        mutableStateOf(false)
    }

    val backgrounds = listOf(
        "Normal",
        "Colorful"
    )

    Column {

        Text(
            text = "Background Style",
            fontFamily = font,
            style = MaterialTheme.typography.headlineSmall
        )

        Box {

            OutlinedButton(
                onClick = { expanded = true }
            ) {
                Text(
                    if (backgroundMode == BackgroundMode.NORMAL)
                        "Normal"
                    else
                        "Colorful"
                )

                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = "Select background"
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                shape = RoundedCornerShape(size = 24.dp)
            ) {
                backgrounds.forEach { background ->
                    DropdownMenuItem(
                        text = {
                            Text(background)
                        },

                        onClick = {
                            onBackgroundChange(
                                if (background == "Normal")
                                    BackgroundMode.NORMAL
                                else
                                    BackgroundMode.COLORFUL
                            )
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}


