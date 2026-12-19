package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AtmosphereVariant
import com.example.ui.components.BinxAppleIcon
import com.example.ui.components.BinxGoldAtmosphere
import com.example.ui.components.BinxGoldGradientButton
import com.example.ui.components.BinxGoldHairline
import com.example.ui.components.BinxGoldMid
import com.example.ui.components.BinxGoldTextBrush
import com.example.ui.components.BinxGoogleIcon
import com.example.ui.components.BinxInputFill
import com.example.ui.components.BinxMonogramEmblem
import com.example.ui.components.BinxMutedText
import com.example.ui.components.BinxSubtleBorder
import com.example.ui.components.BinxWarmWhite

@Composable
fun WelcomeBackScreen(
    onSignInSuccess: (email: String, displayName: String?) -> Unit,
    onSocialSignIn: (providerLabel: String) -> Unit,
    onForgotPasswordMessage: (String) -> Unit,
) {
    var isCreateAccount by remember { mutableStateOf(false) }
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(true) }
    var showForgotDialog by remember { mutableStateOf(false) }
    var resetEmail by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        BinxGoldAtmosphere(variant = AtmosphereVariant.SIGN_IN)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                // Centered BINX monogram emblem
                BinxMonogramEmblem(size = 98.dp)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "B I N X",
                    style = TextStyle(
                        brush = BinxGoldTextBrush,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 6.sp,
                    ),
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Black. Gold. Beyond.",
                    color = BinxWarmWhite.copy(alpha = 0.88f),
                    fontSize = 13.sp,
                    letterSpacing = 2.6.sp,
                    fontWeight = FontWeight.Normal,
                )

                Spacer(modifier = Modifier.height(14.dp))

                Box(
                    modifier = Modifier
                        .width(34.dp)
                        .height(1.5.dp)
                        .background(BinxGoldMid.copy(alpha = 0.55f))
                )

                Spacer(modifier = Modifier.height(26.dp))

                // Heading section
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = if (isCreateAccount) "Create account" else "Welcome back",
                        color = Color.White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = (-0.4).sp,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isCreateAccount) {
                            "Start learning money and education skills free."
                        } else {
                            "Sign in to your account to continue."
                        },
                        color = BinxMutedText,
                        fontSize = 15.sp,
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                AnimatedVisibility(visible = isCreateAccount) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 14.dp),
                    ) {
                        Text(
                            text = "Full Name",
                            color = BinxWarmWhite,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(bottom = 8.dp),
                        )
                        BinxStyledField(
                            value = fullName,
                            onValueChange = { fullName = it },
                            placeholder = "Enter your name",
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Outlined.Person,
                                    contentDescription = null,
                                    tint = BinxGoldMid,
                                    modifier = Modifier.size(20.dp),
                                )
                            },
                            testTag = "auth_name_input",
                        )
                    }
                }

                // Email Field
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Email",
                        color = BinxWarmWhite,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(bottom = 8.dp),
                    )
                    BinxStyledField(
                        value = email,
                        onValueChange = {
                            email = it
                            if (emailError != null) emailError = null
                        },
                        placeholder = "Enter your email",
                        keyboardType = KeyboardType.Email,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Email,
                                contentDescription = null,
                                tint = BinxGoldMid,
                                modifier = Modifier.size(20.dp),
                            )
                        },
                        isError = emailError != null,
                        testTag = "auth_email_input",
                    )
                    if (emailError != null) {
                        Text(
                            text = emailError.orEmpty(),
                            color = MaterialTheme.colorScheme.error,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(start = 4.dp, top = 4.dp),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Password Field
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Password",
                            color = BinxWarmWhite,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Medium,
                        )
                        if (!isCreateAccount) {
                            Text(
                                text = "Forgot password?",
                                color = BinxGoldMid,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable {
                                        resetEmail = email
                                        showForgotDialog = true
                                    }
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                                    .testTag("forgot_password_button"),
                            )
                        }
                    }

                    BinxStyledField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = "Enter your password",
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done,
                        visualTransformation = if (passwordVisible) VisualTransformation.None
                        else PasswordVisualTransformation(),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Lock,
                                contentDescription = null,
                                tint = BinxGoldMid,
                                modifier = Modifier.size(20.dp),
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = { passwordVisible = !passwordVisible },
                                modifier = Modifier.testTag("toggle_password_visibility"),
                            ) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Outlined.VisibilityOff
                                    else Icons.Outlined.Visibility,
                                    contentDescription = if (passwordVisible) "Hide password" else "Show password",
                                    tint = BinxGoldMid.copy(alpha = 0.85f),
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        },
                        testTag = "auth_password_input",
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Remember me row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .clickable { rememberMe = !rememberMe }
                        .testTag("remember_me_row"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .border(
                                width = 1.2.dp,
                                color = if (rememberMe) BinxGoldMid else BinxSubtleBorder,
                                shape = RoundedCornerShape(4.dp),
                            )
                            .background(if (rememberMe) Color(0xFF1F190C) else Color.Transparent),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (rememberMe) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Remembered",
                                tint = BinxGoldMid,
                                modifier = Modifier.size(13.dp),
                            )
                        }
                    }
                    Text(
                        text = "Remember me",
                        color = BinxMutedText,
                        fontSize = 13.5.sp,
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Primary Gold Gradient Button
                BinxGoldGradientButton(
                    text = if (isCreateAccount) "Create Account" else "Sign In",
                    onClick = {
                        val trimmedEmail = email.trim()
                        if (trimmedEmail.isNotEmpty() && !trimmedEmail.contains("@")) {
                            emailError = "Enter a valid email address"
                            return@BinxGoldGradientButton
                        }
                        val resolvedEmail = trimmedEmail.ifEmpty { "alex.rivera@binx.app" }
                        val resolvedName = fullName.trim().ifEmpty { null }
                        onSignInSuccess(resolvedEmail, resolvedName)
                    },
                    testTag = "sign_in_button",
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Create Account / Sign In toggle link
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clickable { isCreateAccount = !isCreateAccount }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .testTag("toggle_account_mode"),
                ) {
                    Text(
                        text = if (isCreateAccount) "Already have an account? " else "Don't have an account? ",
                        color = BinxMutedText,
                        fontSize = 13.5.sp,
                    )
                    Text(
                        text = if (isCreateAccount) "Sign In" else "Create Account",
                        color = BinxGoldMid,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // OR CONTINUE WITH divider
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 0.8.dp,
                        color = BinxSubtleBorder,
                    )
                    Text(
                        text = "OR CONTINUE WITH",
                        color = BinxMutedText.copy(alpha = 0.82f),
                        fontSize = 11.sp,
                        letterSpacing = 1.4.sp,
                        fontWeight = FontWeight.Medium,
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 0.8.dp,
                        color = BinxSubtleBorder,
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Google & Apple outlined buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    SocialAuthButton(
                        label = "Google",
                        icon = { BinxGoogleIcon() },
                        onClick = { onSocialSignIn("Google") },
                        testTag = "google_continue_button",
                        modifier = Modifier.weight(1f),
                    )
                    SocialAuthButton(
                        label = "Apple",
                        icon = { BinxAppleIcon() },
                        onClick = { onSocialSignIn("Apple") },
                        testTag = "apple_continue_button",
                        modifier = Modifier.weight(1f),
                    )
                }

                Spacer(modifier = Modifier.height(26.dp))

                // Bottom "No Ads. Just BINX." pill
                Surface(
                    color = Color(0xFF0E0D0A).copy(alpha = 0.92f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.border(
                        width = 1.dp,
                        color = BinxGoldHairline,
                        shape = RoundedCornerShape(50),
                    ),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = BinxGoldMid,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = buildAnnotatedString {
                                withStyle(SpanStyle(color = BinxWarmWhite.copy(alpha = 0.92f))) {
                                    append("No Ads. Just ")
                                }
                                withStyle(
                                    SpanStyle(
                                        color = BinxGoldMid,
                                        fontWeight = FontWeight.Bold,
                                    )
                                ) {
                                    append("BINX.")
                                }
                            },
                            fontSize = 13.sp,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            containerColor = Color(0xFF14130F),
            titleContentColor = Color.White,
            textContentColor = BinxMutedText,
            title = { Text("Reset password") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Enter your email for a local demo reset confirmation. No external email will be sent in preview mode.",
                        fontSize = 13.5.sp,
                        textAlign = TextAlign.Start,
                    )
                    BinxStyledField(
                        value = resetEmail,
                        onValueChange = { resetEmail = it },
                        placeholder = "you@example.com",
                        keyboardType = KeyboardType.Email,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Email,
                                contentDescription = null,
                                tint = BinxGoldMid,
                                modifier = Modifier.size(18.dp),
                            )
                        },
                        testTag = "reset_email_input",
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showForgotDialog = false
                        onForgotPasswordMessage(
                            "Preview mode: password reset ready for ${resetEmail.trim().ifEmpty { "your account" }}"
                        )
                    },
                ) {
                    Text("Send", color = BinxGoldMid, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showForgotDialog = false }) {
                    Text("Cancel", color = BinxMutedText)
                }
            },
        )
    }
}

@Composable
private fun BinxStyledField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    trailingIcon: (@Composable () -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    isError: Boolean = false,
    testTag: String,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                color = BinxMutedText.copy(alpha = 0.65f),
                fontSize = 14.5.sp,
            )
        },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        singleLine = true,
        isError = isError,
        visualTransformation = visualTransformation,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction,
        ),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = BinxInputFill,
            unfocusedContainerColor = BinxInputFill,
            focusedBorderColor = BinxGoldMid.copy(alpha = 0.85f),
            unfocusedBorderColor = BinxSubtleBorder,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = BinxGoldMid,
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag(testTag),
    )
}

@Composable
private fun SocialAuthButton(
    label: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = Color(0xFF0E0D0B),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .height(50.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = 1.dp,
                color = BinxSubtleBorder,
                shape = RoundedCornerShape(12.dp),
            )
            .clickable(onClick = onClick)
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            icon()
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = label,
                color = BinxWarmWhite,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}
