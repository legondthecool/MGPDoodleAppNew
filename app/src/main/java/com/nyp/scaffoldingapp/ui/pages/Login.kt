package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.ui.user.UiState
import com.nyp.scaffoldingapp.ui.user.UserViewModel
@Composable
fun Page4(
    modifier: Modifier = Modifier,
    userViewModel: UserViewModel = viewModel(),
    onLoginSuccess: () -> Unit = {},
    navigateHome: () -> Unit,
    login: Boolean,
    onLoginChange: () -> Unit,
    selectedFont: String,
) {
    val BRS_Font =  getAppFont(selectedFont)
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    val state by userViewModel.state.collectAsState()
    var loginError by rememberSaveable { mutableStateOf(false) }
    var loginAttempt by rememberSaveable { mutableStateOf(false) }
    var showWelcomeDialog by rememberSaveable { mutableStateOf(false)
    }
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
                if (
                    email == user.email &&
                    password == user.password
                ) {
                    onLoginChange()
                    showWelcomeDialog = true
                    navigateHome()
                } else {
                    loginError = true
                }

                loginAttempt = false
            }
        }
    }
    Spacer(Modifier.height(15.dp))
    Column(
        modifier.fillMaxSize().background(Color.LightGray).verticalScroll(rememberScrollState()).border(width = 12.dp, color = Color.Gray, shape = RectangleShape),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = " ",
            modifier = Modifier.size(48.dp)
        )
        Spacer(Modifier.height(125.dp))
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
            modifier = Modifier.width(300.dp),
            singleLine = true
        )
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.width(300.dp),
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
                    if (showWelcomeDialog) {
                        AlertDialog(
                            onDismissRequest = { showWelcomeDialog = false },
                            title = { Text("Welcome") },
                            text = { Text("Welcome ${user.name}!") },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        showWelcomeDialog = false
                                        onLoginChange()
                                        navigateHome()
                                    }
                                ) {
                                    Text("OK")
                                }
                            }
                        )
                    }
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




