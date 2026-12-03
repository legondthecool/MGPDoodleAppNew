package com.nyp.scaffoldingapp.ui.pages

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.R
import com.nyp.scaffoldingapp.ui.user.UiState
import com.nyp.scaffoldingapp.ui.user.UserViewModel

/**
 * Page 4 — the game launcher.
 *
 * The button is deliberately NOT wired up. Connecting it to a LibGDX
 * Activity is Assignment 2, and it is taught in the Week 9 session:
 *
 *   - launching an Activity for a result
 *   - passing a value back, and what happens when there isn't one
 *   - the lifecycle trap that leaks on the second launch
 *
 * See the Week 9 slides. Do not guess at it from here.
 */



@Composable
fun Page4(
    modifier: Modifier = Modifier,
    userViewModel: UserViewModel = viewModel(),
    onLoginSuccess: () -> Unit = {},
    navigateHome: () -> Unit,
    login: Boolean,
    onLoginChange: () -> Unit,
) {
    val BRS_Font = FontFamily(Font(R.font.brs))
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val state by userViewModel.state.collectAsState()
    var loginError by remember { mutableStateOf(false) }
    var loginAttempt by remember { mutableStateOf(false) }
    LaunchedEffect(state, loginAttempt) {

        if (
            loginAttempt &&
            state is UiState.Ready
        ) {

            if (
                loginAttempt &&
                state is UiState.Ready
            ) {

                val user = (state as UiState.Ready).user
                Log.d("LOGIN", "Entered email = '$email'")
                Log.d("LOGIN", "Entered password = '$password'")
                Log.d("LOGIN", "Expected email = '${user.email}'")
                Log.d("LOGIN", "Expected password = '${user.password}'")
                if (
                    email == user.email &&
                    password == user.password
                ) {
                    onLoginChange()
                    navigateHome()
                } else {
                    loginError = true
                }

                loginAttempt = false
            }
        }
    }

    Column(
        modifier.fillMaxSize().background(Color.LightGray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = " ",
            modifier = Modifier.size(48.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Log in to your account",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = BRS_Font
        )

        Spacer(Modifier.height(32.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true
        )
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true
        )
        Spacer(Modifier.height(24.dp))
        if (state == UiState.Idle || state == UiState.Failed("Connection Timed Out")) {
            Button(
                onClick = {
                    loginAttempt = true
                    userViewModel.load()
                },
                modifier = Modifier.width(240.dp).height(56.dp)
            ) {
                Text("Log in", fontFamily = BRS_Font)
            }
        }
        else {
            Button(
                onClick = {
                    loginAttempt = true
                    userViewModel.load()
                },
                modifier = Modifier.width(240.dp).height(56.dp)
            ) {
                Text("Retry", fontFamily = BRS_Font)
            }
        }

        Spacer(Modifier.height(17.dp))

        when (state) {
            is UiState.Idle ->{
                Text(
                    "Guest account.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = BRS_Font
                )
            }
            is UiState.Loading -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    CircularProgressIndicator()

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Text(
                        "Loading",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = BRS_Font
                    )
                }
            }
            is UiState.Ready -> {

                val user = (state as UiState.Ready).user
                if (!loginError) {
                    Text(
                        "Welcome " + user.name,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = BRS_Font,
                    )
                    Spacer(modifier.height(24.dp))
                    Text(
                        user.city,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = BRS_Font,
                    )
                }
                else{
                    Text(
                        "Incorrect Email or Password",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Red,
                        fontFamily = BRS_Font
                    )
                }
            }
            is UiState.Failed -> {
                val error = (state as UiState.Failed).message
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = error,
                        color = Color.Red
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Button(
                        onClick = {
                            userViewModel.load()
                        }
                    ) {
                        Text("Retry", fontFamily = BRS_Font)
                    }
                }
            }
        }
        Spacer(Modifier.height(1.dp))
    }
}



