package com.womenssaloon99.womenssaloon99

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.womenssaloon99.womenssaloon99.utils.AuthState
import com.womenssaloon99.womenssaloon99.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var phone by remember {
                mutableStateOf("")
            }

            var otp by remember {
                mutableStateOf("")
            }

            var verificationId by remember {
                mutableStateOf("")
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                    },
                    label = {
                        Text("Phone Number")
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        viewModel.sendOtp(
                            "+91$phone",
                            this@MainActivity
                        )
                    }
                ) {

                    Text("Send OTP")
                }

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = otp,
                    onValueChange = {
                        otp = it
                    },
                    label = {
                        Text("Enter OTP")
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        viewModel.verifyOtp(
                            verificationId,
                            otp
                        )
                    }
                ) {

                    Text("Verify OTP")
                }
            }

            LaunchedEffect(Unit) {

                lifecycleScope.launch {

                    viewModel.authState.collect {

                        when (it) {

                            is AuthState.CodeSent -> {

                                verificationId =
                                    it.verificationId

                                Toast.makeText(
                                    this@MainActivity,
                                    "OTP Sent",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            is AuthState.Success -> {

                                Toast.makeText(
                                    this@MainActivity,
                                    "Login Success",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            is AuthState.Error -> {

                                Toast.makeText(
                                    this@MainActivity,
                                    it.message,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            else -> {}
                        }
                    }
                }
            }
        }
    }
}