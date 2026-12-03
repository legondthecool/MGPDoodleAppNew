package com.nyp.scaffoldingapp.ui.user

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nyp.scaffoldingapp.data.UserApi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException

class UserViewModel() : ViewModel() {

    // Private and mutable inside; public and read-only outside.
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state
    init {

    }
    fun logout() {
        _state.value = UiState.Loading
    }
    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                val user = UserApi.fetchUser()
                _state.value = UiState.Ready(user)
            } catch (e: SocketTimeoutException) {
                _state.value = UiState.Failed("Connection Timed Out")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = UiState.Failed(
                    "Unable to load user data. Please check your connection and try again."
                )
            }
        }
    }
}
