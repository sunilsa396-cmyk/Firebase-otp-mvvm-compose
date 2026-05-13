package com.womenssaloon99.womenssaloon99.data.repository

import android.app.Activity
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.womenssaloon99.womenssaloon99.utils.AuthState
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.util.concurrent.TimeUnit

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    fun sendOtp(
        phone: String,
        activity: Activity
    ): Flow<AuthState> = callbackFlow {

        trySend(AuthState.Loading)

        val callbacks =
            object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                override fun onVerificationCompleted(
                    credential: PhoneAuthCredential
                ) {

                    auth.signInWithCredential(credential)
                        .addOnCompleteListener {

                            if (it.isSuccessful) {
                                trySend(AuthState.Success)
                            }
                        }
                }

                override fun onVerificationFailed(
                    e: FirebaseException
                ) {

                    trySend(
                        AuthState.Error(
                            e.message ?: "Failed"
                        )
                    )
                }

                override fun onCodeSent(
                    verificationId: String,
                    token: PhoneAuthProvider.ForceResendingToken
                ) {

                    trySend(
                        AuthState.CodeSent(
                            verificationId
                        )
                    )
                }
            }

        val options =
            PhoneAuthOptions.newBuilder(auth)
                .setPhoneNumber(phone)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(activity)
                .setCallbacks(callbacks)
                .build()

        PhoneAuthProvider.verifyPhoneNumber(options)

        awaitClose { }
    }

    suspend fun verifyOtp(
        verificationId: String,
        otp: String
    ): AuthState {

        return try {

            val credential =
                PhoneAuthProvider.getCredential(
                    verificationId,
                    otp
                )

            auth.signInWithCredential(credential).await()

            AuthState.Success

        } catch (e: Exception) {

            AuthState.Error(
                e.message ?: "OTP Failed"
            )
        }
    }
}