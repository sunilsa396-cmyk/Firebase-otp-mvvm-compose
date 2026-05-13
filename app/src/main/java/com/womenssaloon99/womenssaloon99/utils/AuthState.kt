package com.womenssaloon99.womenssaloon99.utils

sealed class AuthState {

    object Idle : AuthState()

    object Loading : AuthState()

    data class CodeSent(
        val verificationId: String
    ) : AuthState()

    object Success : AuthState()

    data class Error(
        val message: String
    ) : AuthState()
}