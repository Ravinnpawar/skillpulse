package com.vibe.skillpulse.ui.screens.login

import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.vibe.skillpulse.ui.theme.*
import com.vibe.skillpulse.ui.theme.themeColors
import com.vibe.skillpulse.ui.viewmodels.AuthState
import com.vibe.skillpulse.ui.viewmodels.AuthViewModel

@Composable
fun LoginScreen(
    onNavigateToOnboarding: () -> Unit,
    onContinueAsGuest: () -> Unit,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val colors = themeColors()
    val authState by authViewModel.authState.collectAsState()
    val isLoading by authViewModel.isLoading.collectAsState()
    
    // State for email/password login
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoginMode by remember { mutableStateOf(true) }
    var showPassword by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    
    // Google Sign-In launcher
    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)
                account.idToken?.let { token ->
                    authViewModel.signInWithGoogle(token)
                } ?: run {
                    // Handle case where idToken is null
                    errorMessage = "Google Sign-In failed: No token received"
                    showError = true
                }
            } catch (e: ApiException) {
                // Handle sign-in failure
                errorMessage = "Google Sign-In failed: ${e.message}"
                showError = true
            }
        } else {
            errorMessage = "Google Sign-In was cancelled"
            showError = true
        }
    }
    
    // Handle authentication state changes
    LaunchedEffect(authState) {
        when (val currentState = authState) {
            is AuthState.Authenticated -> {
                println("Authentication successful: ${currentState.user.email}")
                // Clear form data
                email = ""
                password = ""
                showError = false
                errorMessage = ""
                onNavigateToOnboarding()
            }
            is AuthState.Error -> {
                // Handle error (could show a snackbar or toast)
                errorMessage = currentState.message
                showError = true
                println("Authentication error: ${currentState.message}")
            }
            is AuthState.Loading -> {
                println("Authentication loading...")
            }
            is AuthState.Unauthenticated -> {
                println("User is unauthenticated")
            }
        }
    }
    
    // Google Sign-In function
    fun signInWithGoogle() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken("YOUR_ACTUAL_WEB_CLIENT_ID_HERE") // Replace this with your actual web client ID from Firebase Console
            .requestEmail()
            .build()
        
        val googleSignInClient = GoogleSignIn.getClient(context, gso)
        googleSignInLauncher.launch(googleSignInClient.signInIntent)
    }

    // Email/Password authentication function
    fun authenticateWithEmailAndPassword() {
        if (email.isNotBlank() && password.isNotBlank()) {
            // Basic email validation
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                errorMessage = "Please enter a valid email address"
                showError = true
                return
            }
            
            // Basic password validation
            if (password.length < 6) {
                errorMessage = "Password must be at least 6 characters long"
                showError = true
                return
            }
            
            if (isLoginMode) {
                authViewModel.signInWithEmailAndPassword(email, password)
            } else {
                authViewModel.createUserWithEmailAndPassword(email, password)
            }
        } else {
            errorMessage = "Please fill in all fields"
            showError = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        colors.backgroundPrimary,
                        colors.backgroundSecondary
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Header
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Welcome to",
                    fontSize = 24.sp,
                    color = colors.textSecondary
                )
                
                Text(
                    text = "SkillPulse",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Level Up Your Skills. Earn. Compete. Grow.",
                    fontSize = 16.sp,
                    color = colors.textSecondary,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
            
            Spacer(modifier = Modifier.height(64.dp))
            
            // Email/Password Login Form
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Email Input
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colors.primary,
                        unfocusedBorderColor = colors.textTertiary,
                        focusedLabelColor = colors.primary,
                        unfocusedLabelColor = colors.textSecondary
                    ),
                    singleLine = true,
                    enabled = !isLoading
                )
                
                // Password Input
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colors.primary,
                        unfocusedBorderColor = colors.textTertiary,
                        focusedLabelColor = colors.primary,
                        unfocusedLabelColor = colors.textSecondary
                    ),
                    singleLine = true,
                    enabled = !isLoading,
                    visualTransformation = if (showPassword) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                    trailingIcon = {
                        IconButton(
                            onClick = { showPassword = !showPassword },
                            enabled = !isLoading
                        ) {
                            Icon(
                                imageVector = if (showPassword) {
                                    Icons.Default.Visibility
                                } else {
                                    Icons.Default.VisibilityOff
                                },
                                contentDescription = if (showPassword) "Hide password" else "Show password",
                                tint = colors.textSecondary
                            )
                        }
                    }
                )
                
                // Helper text
                Text(
                    text = if (isLoginMode) {
                        "Enter your password to sign in"
                    } else {
                        "Password must be at least 6 characters long"
                    },
                    color = colors.textTertiary,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 4.dp)
                )
                
                // Forgot Password (only show in login mode)
                if (isLoginMode) {
                    TextButton(
                        onClick = { /* TODO: Implement forgot password */ },
                        enabled = !isLoading,
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(
                            text = "Forgot Password?",
                            color = colors.primary,
                            fontSize = 12.sp
                        )
                    }
                }
                
                // Login/Signup Button
                Button(
                    onClick = { authenticateWithEmailAndPassword() },
                    enabled = !isLoading && email.isNotBlank() && password.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = colors.surfacePrimary
                        )
                    } else {
                        Text(
                            text = if (isLoginMode) "Sign In" else "Sign Up",
                            fontSize = 16.sp,
                            color = colors.surfacePrimary
                        )
                    }
                }
                
                // Toggle between Login and Signup
                TextButton(
                    onClick = { isLoginMode = !isLoginMode },
                    enabled = !isLoading
                ) {
                    Text(
                        text = if (isLoginMode) "Don't have an account? Sign Up" else "Already have an account? Sign In",
                        color = colors.primary,
                        fontSize = 14.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Divider
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(
                    modifier = Modifier.weight(1f),
                    color = colors.textTertiary
                )
                Text(
                    text = "OR",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = colors.textTertiary,
                    fontSize = 14.sp
                )
                Divider(
                    modifier = Modifier.weight(1f),
                    color = colors.textTertiary
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Login Options
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Google Sign In
                Button(
                    onClick = { signInWithGoogle() },
                    enabled = !isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.surfaceSecondary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = colors.textPrimary
                        )
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "G",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.error
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Continue with Google",
                                fontSize = 16.sp,
                                color = colors.textPrimary
                            )
                        }
                    }
                }
                
                // Microsoft Sign In
                Button(
                    onClick = { /* TODO: Implement Microsoft Sign In */ },
                    enabled = !isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.surfaceSecondary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "M",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.primary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Continue with Microsoft",
                            fontSize = 16.sp,
                            color = colors.textPrimary
                        )
                    }
                }
                
                // Cognizant SSO
                Button(
                    onClick = { /* TODO: Implement Cognizant SSO */ },
                    enabled = !isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.surfaceSecondary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "C",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.success
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Continue with Cognizant SSO",
                            fontSize = 16.sp,
                            color = colors.textPrimary
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Error Display
            if (showError && errorMessage.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = colors.error.copy(alpha = 0.1f)
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, colors.error)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Error, // Using any icon as error indicator
                            contentDescription = "Error",
                            tint = colors.error,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = errorMessage,
                            color = colors.error,
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { 
                                showError = false
                                errorMessage = ""
                            }
                        ) {
                            Text(
                                text = "×",
                                color = colors.error,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
            
            // Continue as Guest
            OutlinedButton(
                onClick = onContinueAsGuest,
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = colors.textSecondary
                )
            ) {
                Text(
                    text = "Continue as Guest",
                    fontSize = 16.sp
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Demo note
            Text(
                text = "Demo Mode - No authentication required",
                fontSize = 12.sp,
                color = colors.textTertiary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}
