package com.nyp.scaffoldingapp.ui.user

import com.nyp.scaffoldingapp.data.User

/** Every state the screen can be in. Nothing else is possible. */
sealed interface UiState {
    data object Loading : UiState
    data object Idle : UiState
    data class Ready(val user: User) : UiState
    data class Failed(val message: String) : UiState

}
