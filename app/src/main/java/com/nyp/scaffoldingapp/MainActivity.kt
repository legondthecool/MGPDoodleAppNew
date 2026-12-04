package com.nyp.scaffoldingapp
import android.app.Activity
import androidx.activity.compose.BackHandler
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.BorderColor
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.ui.pages.*
import com.nyp.scaffoldingapp.ui.theme.ScaffoldingTheme
import com.nyp.scaffoldingapp.ui.user.UserViewModel
import kotlinx.coroutines.launch
import kotlin.String
enum class Tab(val label: String, @DrawableRes val icon: Int) {
    PAGE1("Page 1", R.drawable.ic_home),
    PAGE2("Page 2", R.drawable.ic_email),
    PAGE3("Page 3", R.drawable.ic_list),
    PAGE4("Page 4", R.drawable.ic_star)
}
enum class BackgroundMode {
    NORMAL,
    COLORFUL
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var darkMode by rememberSaveable {
                mutableStateOf(false)
            }
            var selectedFont by rememberSaveable {
                mutableStateOf("Default(galafera)")
            }
            var backgroundMode by rememberSaveable {
                mutableStateOf(BackgroundMode.COLORFUL)
            }
            ScaffoldingTheme(
                darkTheme = darkMode
            ) {
                AppScaffold(
                    darkMode = darkMode,
                    onDarkModeChange = {
                        darkMode = it
                    },
                    selectedFont = selectedFont,
                    onFontChange = {
                        selectedFont = it
                    },
                    backgroundMode = backgroundMode,
                    onBackgroundChange = {backgroundMode = it}
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    selectedFont: String,
    onFontChange: (String) -> Unit,
    backgroundMode: BackgroundMode,
    onBackgroundChange: (BackgroundMode) -> Unit
) {
    val BRS_Font = getAppFont(selectedFont)
    val userViewModel: UserViewModel = viewModel()
    var selectedTab by rememberSaveable { mutableStateOf(Tab.PAGE1) }
    var brightness by rememberSaveable { mutableFloatStateOf(0.5f) }
    var showLogoutDialog by rememberSaveable { mutableStateOf(false) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    var login by rememberSaveable{mutableStateOf(false)}
    val scope = rememberCoroutineScope()
    var showExitDialog by rememberSaveable { mutableStateOf(false) }
    val activity = LocalContext.current as? Activity
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = {
                showLogoutDialog = false
            },

            title = {
                Text("Log Out")
            },

            text = {
                Text("Are you sure you want to log out?")
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        login = false
                        userViewModel.logout()
                        selectedTab = Tab.PAGE4
                        showLogoutDialog = false
                    }
                ) {
                    Text("Yes")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                    }
                ) {
                    Text("No")
                }
            }
        )
    }
    BackHandler {
        if (selectedTab == Tab.PAGE1) {
            showExitDialog = true
        } else {
            selectedTab = Tab.PAGE1
        }}
    if (showExitDialog) {

        AlertDialog(
            onDismissRequest = {
                showExitDialog = false
            },

            title = {
                Text("Exit App")
            },

            text = {
                Text("Are you sure you want to exit?")
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        activity?.finish()
                    }
                ) {
                    Text("Exit")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showExitDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerContainerColor = Color.Black.copy(alpha = 0.7f)) {

                Text(
                    "Menu",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Home", fontFamily = BRS_Font) },
                    selected = selectedTab == Tab.PAGE1,
                    onClick = {
                        selectedTab = Tab.PAGE1
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = " ",
                            modifier = Modifier.size(16.dp)
                        )
                    },
                )
                //settings
                NavigationDrawerItem(
                    label = { Text("Settings", fontFamily = BRS_Font) },
                    selected = selectedTab == Tab.PAGE2,
                    onClick = {
                        selectedTab = Tab.PAGE2
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = " ",
                            modifier = Modifier.size(16.dp)
                        )
                    },
                )

                NavigationDrawerItem(
                    label = { Text("Sketch", fontFamily = BRS_Font)},
                    selected = selectedTab == Tab.PAGE3,
                    onClick = {
                        selectedTab = Tab.PAGE3
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.BorderColor,
                            contentDescription = " ",
                            modifier = Modifier.size(16.dp)
                        )
                    },

                    )

                if (!login) {
                    NavigationDrawerItem(
                        label = { Text("Log in", fontFamily = BRS_Font) },
                        selected = selectedTab == Tab.PAGE4,
                        onClick = {
                            selectedTab = Tab.PAGE4
                            scope.launch {
                                drawerState.close()
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = " ",
                                modifier = Modifier.size(16.dp)
                            )
                        },
                    )
                }
                else {
                    NavigationDrawerItem(
                        label = { Text("Log out", fontFamily = BRS_Font) },
                        selected = selectedTab == Tab.PAGE4,
                        onClick = {
                            showLogoutDialog = true;
                            scope.launch {
                                drawerState.close()
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Logout,
                                contentDescription = " ",
                                modifier = Modifier.size(16.dp)
                            )
                        },
                    )
                }

            }
        }
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Doodle",
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = BRS_Font,
                        color = Color.White
                    )},
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Black
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    },
                    actions = {
                        if (!login) {
                            Button(
                                onClick = { selectedTab = Tab.PAGE4 },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray.copy(alpha = 0.35f)),
                                modifier = Modifier.padding(horizontal = 15.dp)
                            ) {
                                Text("Login", fontFamily = BRS_Font)
                                Spacer(modifier = Modifier.width(5.dp))
                                Icon(
                                    imageVector =  Icons.Default.Login,
                                    contentDescription = "Login"
                                )
                            }
                        }
                        else{
                            Button(
                                onClick = { showLogoutDialog = true;},
                                colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray.copy(alpha = 0.35f)),
                                modifier = Modifier.padding(horizontal = 15.dp)
                            ) {
                                Text("Logout", fontFamily = BRS_Font)
                                Spacer(modifier = Modifier.width(5.dp))
                                Icon(
                                    imageVector = Icons.Default.Logout,
                                    contentDescription = "Logout"
                                )
                            }
                        }
                    }
                )
            }
        ) { padding ->

                Box(
                Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .background(
                        getAppBackground(
                            page = selectedTab,
                            backgroundMode = backgroundMode,
                        )
                    )
                )
            when (selectedTab) {
                Tab.PAGE1 -> Page1(
                    navigateToCanvas = { selectedTab = Tab.PAGE3 },
                    selectedFont = selectedFont
                )
                Tab.PAGE2 -> Page2(
                    darkMode = darkMode,
                    onDarkModeChange = onDarkModeChange,
                    brightness = brightness,
                    onBrightnessChange = { brightness = it },
                    selectedFont = selectedFont,
                    onFontChange = onFontChange,
                    backgroundMode = backgroundMode,
                    onBackgroundChange = onBackgroundChange
                )

                Tab.PAGE3 -> Page3(selectedFont = selectedFont)
                Tab.PAGE4 -> Page4(
                    navigateHome = { selectedTab = Tab.PAGE1 },
                    login = login,
                    onLoginChange = {
                        login = true
                    } ,
                    selectedFont = selectedFont
                )
            }
        }
    }
}

@Composable
fun Status(loading: Boolean) {
    if (loading) {
        Text("Loading...")
    } else {
        Text("Done")
    }
}
@Composable
fun getAppBackground(
    page: Tab,
    backgroundMode: BackgroundMode
): Brush {

    // Normal mode: black or white
    if (backgroundMode == BackgroundMode.NORMAL) {
        return SolidColor(
            Color.Transparent,
        )
    }

    // Colorful mode: individual page gradients
    return when (page) {

        Tab.PAGE1 -> Brush.verticalGradient(
            listOf(Color.Red, Color.Green)
        )

        Tab.PAGE2 -> Brush.verticalGradient(
            listOf(Color.Green, Color.Blue)
        )

        Tab.PAGE3 -> Brush.verticalGradient(
            listOf(Color.Blue, Color.Magenta)
        )

        Tab.PAGE4 -> Brush.verticalGradient(
            listOf(Color.LightGray, Color.LightGray)
        )
    }
}
