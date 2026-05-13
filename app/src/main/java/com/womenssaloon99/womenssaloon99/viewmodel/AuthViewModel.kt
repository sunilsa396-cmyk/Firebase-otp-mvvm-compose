package com.womenssaloon99.womenssaloon99.viewmodel

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.womenssaloon99.womenssaloon99.data.repository.AuthRepository
import com.womenssaloon99.womenssaloon99.utils.AuthState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _authState =
        MutableStateFlow<AuthState>(AuthState.Idle)

    val authState: StateFlow<AuthState> = _authState

    fun sendOtp(
        phone: String,
        activity: Activity
    ) {

        viewModelScope.launch {

            repository.sendOtp(phone, activity)
                .collect {

                    _authState.value = it
                }
        }
    }

    fun verifyOtp(
        verificationId: String,
        otp: String
    ) {

        viewModelScope.launch {

            _authState.value = AuthState.Loading

            _authState.value =
                repository.verifyOtp(
                    verificationId,
                    otp
                )
        }
    }
}