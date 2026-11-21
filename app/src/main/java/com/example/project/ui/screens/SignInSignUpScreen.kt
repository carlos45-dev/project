package com.example.project.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.example.project.ui.theme.AlendoBorderGray
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText
import com.example.project.ui.theme.AlendoBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInSignUpScreen(
    onDismiss: () -> Unit,
    onSuccessfulAuth: (name: String, email: String, role: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isSignUpMode by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var selectedRole by remember { mutableStateOf("Guest") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val auth = remember {
        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context)
            }
            FirebaseAuth.getInstance()
        } catch (_: Exception) {
            null
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Top Bar with Close button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = AlendoDarkText
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isSignUpMode) "Finish signing up" else "Log in or sign up",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AlendoDarkText
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Welcome to alendoHome",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = AlendoDarkText
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Mode tabs / toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF7F7F7), RoundedCornerShape(12.dp))
                    .padding(4.dp)
            ) {
                TabButton(
                    text = "Log In",
                    selected = !isSignUpMode,
                    onClick = {
                        isSignUpMode = false
                        errorMessage = null
                    },
                    modifier = Modifier.weight(1f)
                )
                TabButton(
                    text = "Sign Up",
                    selected = isSignUpMode,
                    onClick = {
                        isSignUpMode = true
                        errorMessage = null
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Account Role Selector
            Text(
                text = "Account Role",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = AlendoDarkText
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Guest", "Host").forEach { role ->
                    val isSelected = selectedRole.equals(role, ignoreCase = true)
                    Surface(
                        onClick = { selectedRole = role },
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) AlendoBlue else Color(0xFFF7F7F7),
                        border = BorderStroke(1.dp, if (isSelected) AlendoBlue else AlendoBorderGray),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 10.dp)) {
                            Text(
                                text = role,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.White else AlendoDarkText
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Form inputs
            if (isSignUpMode) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it; errorMessage = null },
                    label = { Text("Full Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = AlendoGrayText) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = AlendoDarkText,
                        unfocusedTextColor = AlendoDarkText,
                        focusedBorderColor = AlendoDarkText,
                        unfocusedBorderColor = AlendoBorderGray,
                        focusedLabelColor = AlendoDarkText,
                        unfocusedLabelColor = AlendoGrayText,
                        cursorColor = AlendoDarkText
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            OutlinedTextField(
                value = email,
                onValueChange = { email = it; errorMessage = null },
                label = { Text("Email address") },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = AlendoGrayText) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = AlendoDarkText,
                    unfocusedTextColor = AlendoDarkText,
                    focusedBorderColor = AlendoDarkText,
                    unfocusedBorderColor = AlendoBorderGray,
                    focusedLabelColor = AlendoDarkText,
                    unfocusedLabelColor = AlendoGrayText,
                    cursorColor = AlendoDarkText
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it; errorMessage = null },
                label = { Text("Password") },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = AlendoGrayText) },
                trailingIcon = {
                    IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                        Icon(
                            imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (isPasswordVisible) "Hide password" else "Show password",
                            tint = AlendoGrayText
                        )
                    }
                },
                visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = AlendoDarkText,
                    unfocusedTextColor = AlendoDarkText,
                    focusedBorderColor = AlendoDarkText,
                    unfocusedBorderColor = AlendoBorderGray,
                    focusedLabelColor = AlendoDarkText,
                    unfocusedLabelColor = AlendoGrayText,
                    cursorColor = AlendoDarkText
                ),
                modifier = Modifier.fillMaxWidth()
            )

            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = errorMessage!!,
                    color = Color(0xFFC62828), // Red error color
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Authentication is securely powered by Firebase. By continuing, you agree to our Terms and Privacy Policy.",
                fontSize = 12.sp,
                color = AlendoGrayText,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    if (email.isBlank() || password.isBlank() || (isSignUpMode && name.isBlank())) {
                        errorMessage = "Please fill in all required fields."
                    } else if (password.length < 6) {
                        errorMessage = "Password should be at least 6 characters."
                    } else {
                        isLoading = true
                        errorMessage = null
                        val derivedName = if (isSignUpMode && name.isNotBlank()) name else email.substringBefore("@").replaceFirstChar { it.uppercase() }

                        if (auth != null) {
                            if (isSignUpMode) {
                                auth.createUserWithEmailAndPassword(email, password)
                                    .addOnCompleteListener { task ->
                                        isLoading = false
                                        if (task.isSuccessful) {
                                            onSuccessfulAuth(derivedName, email, selectedRole)
                                        } else {
                                            val raw = task.exception?.localizedMessage ?: ""
                                            errorMessage = when {
                                                raw.contains("already in use", ignoreCase = true) -> "This email address is already registered."
                                                raw.contains("malformed", ignoreCase = true) || raw.contains("invalid email", ignoreCase = true) -> "Please enter a valid email address."
                                                else -> "Sign up failed. Please try again."
                                            }
                                        }
                                    }
                            } else {
                                auth.signInWithEmailAndPassword(email, password)
                                    .addOnCompleteListener { task ->
                                        isLoading = false
                                        if (task.isSuccessful) {
                                            val userEmail = auth.currentUser?.email ?: email
                                            onSuccessfulAuth(derivedName, userEmail, selectedRole)
                                        } else {
                                            errorMessage = "Incorrect email or password."
                                        }
                                    }
                            }
                        } else {
                            isLoading = false
                            errorMessage = "Firebase Authentication is not available."
                        }
                    }
                },
                enabled = !isLoading,
                colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                } else {
                    Text(
                        text = if (isSignUpMode) "Create Account as $selectedRole" else "Log In as $selectedRole",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun TabButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(40.dp),
        shape = RoundedCornerShape(10.dp),
        color = if (selected) Color.White else Color.Transparent,
        shadowElevation = if (selected) 2.dp else 0.dp
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = text,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = if (selected) AlendoDarkText else AlendoGrayText
            )
        }
    }
}
