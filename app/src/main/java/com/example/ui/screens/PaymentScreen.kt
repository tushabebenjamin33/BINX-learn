package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.LockOpen
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonChecked
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.PaymentProvider
import com.example.ui.components.AtmosphereVariant
import com.example.ui.components.BinxCardGradientBrush
import com.example.ui.components.BinxGoldAtmosphere
import com.example.ui.components.BinxGoldBright
import com.example.ui.components.BinxGoldGradientButton
import com.example.ui.components.BinxGoldHairline
import com.example.ui.components.BinxGoldMid
import com.example.ui.components.BinxGoldTextBrush
import com.example.ui.components.BinxInputFill
import com.example.ui.components.BinxMutedText
import com.example.ui.components.BinxSubtleBorder
import com.example.ui.components.BinxWarmWhite
import com.example.ui.components.BinxWordmarkHeader
import kotlinx.coroutines.delay

private enum class CheckoutStage {
    FORM,
    PROCESSING,
    SUCCESS,
}

@Composable
fun PaymentScreen(
    alreadyUnlocked: Boolean,
    existingProvider: PaymentProvider?,
    existingRef: String?,
    onBack: () -> Unit,
    onConfirmUnlock: (provider: PaymentProvider, phoneDigits: String) -> String,
    onContinueToMoneyLessons: () -> Unit,
) {
    var selectedProvider by remember { mutableStateOf(existingProvider ?: PaymentProvider.MTN) }
    var phoneNumber by remember { mutableStateOf("") }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var stage by remember {
        mutableStateOf(if (alreadyUnlocked) CheckoutStage.SUCCESS else CheckoutStage.FORM)
    }
    var receiptRef by remember { mutableStateOf(existingRef ?: "BX-500001") }

    LaunchedEffect(stage) {
        if (stage == CheckoutStage.PROCESSING) {
            delay(1400L)
            val digits = phoneNumber.filter { it.isDigit() }
            receiptRef = onConfirmUnlock(selectedProvider, digits)
            stage = CheckoutStage.SUCCESS
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        BinxGoldAtmosphere(variant = AtmosphereVariant.SIGN_IN)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 480.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                Spacer(modifier = Modifier.height(6.dp))

                // Top header with back arrow + BINX wordmark
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        color = Color(0xFF13120F),
                        shape = CircleShape,
                        modifier = Modifier.border(1.dp, BinxSubtleBorder, CircleShape),
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("payment_back_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = BinxWarmWhite,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                    BinxWordmarkHeader()
                    Spacer(modifier = Modifier.size(48.dp))
                }

                Spacer(modifier = Modifier.height(18.dp))

                AnimatedContent(
                    targetState = stage,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "payment_stage",
                ) { currentStage ->
                    when (currentStage) {
                        CheckoutStage.FORM -> {
                            CheckoutFormContent(
                                selectedProvider = selectedProvider,
                                phoneNumber = phoneNumber,
                                phoneError = phoneError,
                                onSelectProvider = {
                                    selectedProvider = it
                                    phoneError = null
                                },
                                onPhoneChange = { input ->
                                    val filtered = input.filter { it.isDigit() }.take(10)
                                    phoneNumber = filtered
                                    if (phoneError != null) phoneError = null
                                },
                            )
                        }

                        CheckoutStage.PROCESSING -> {
                            ProcessingStateContent(
                                provider = selectedProvider,
                                phoneDigits = phoneNumber,
                            )
                        }

                        CheckoutStage.SUCCESS -> {
                            SuccessStateContent(
                                provider = existingProvider ?: selectedProvider,
                                receiptRef = receiptRef,
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // Bottom pinned CTA
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 480.dp)
                    .padding(top = 6.dp, bottom = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                when (stage) {
                    CheckoutStage.FORM -> {
                        BinxGoldGradientButton(
                            text = "Pay Sh. 5,000",
                            onClick = {
                                val digits = phoneNumber.filter { it.isDigit() }
                                if (digits.length < 9) {
                                    phoneError = "Enter a valid ${selectedProvider.shortLabel} number (9–10 digits)"
                                    return@BinxGoldGradientButton
                                }
                                stage = CheckoutStage.PROCESSING
                            },
                            testTag = "pay_submit_button",
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.VerifiedUser,
                                contentDescription = null,
                                tint = BinxGoldMid,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = "Preview checkout · No real charge · No Ads",
                                color = BinxMutedText,
                                fontSize = 12.sp,
                            )
                        }
                    }

                    CheckoutStage.PROCESSING -> {
                        Text(
                            text = "Waiting for confirmation…",
                            color = BinxGoldBright,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Medium,
                        )
                    }

                    CheckoutStage.SUCCESS -> {
                        BinxGoldGradientButton(
                            text = "Start Money Lessons",
                            onClick = onContinueToMoneyLessons,
                            testTag = "payment_continue_button",
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CheckoutFormContent(
    selectedProvider: PaymentProvider,
    phoneNumber: String,
    phoneError: String?,
    onSelectProvider: (PaymentProvider) -> Unit,
    onPhoneChange: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        // Price Hero Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(BinxCardGradientBrush)
                .border(1.dp, BinxGoldHairline, RoundedCornerShape(22.dp))
                .padding(20.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF261E0C))
                            .border(1.dp, BinxGoldMid, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LockOpen,
                            contentDescription = null,
                            tint = BinxGoldBright,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    Column {
                        Text(
                            text = "Unlock Money Lessons",
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "One-time payment · Instant access · No Ads",
                            color = BinxMutedText,
                            fontSize = 12.5.sp,
                        )
                    }
                }

                Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Sh. 5,000",
                        style = TextStyle(
                            brush = BinxGoldTextBrush,
                            fontSize = 40.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-1).sp,
                        ),
                    )
                    Text(
                        text = "one-time",
                        color = BinxMutedText,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 8.dp),
                    )
                }

                HorizontalDivider(color = BinxSubtleBorder, thickness = 0.8.dp)

                Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    UnlockBullet("All 8 Phone Money Making guides (incl. Dropshipping)")
                    UnlockBullet("Start with 5k (all 6 guided lessons)")
                    UnlockBullet("Smart Budgeting & Investing Money courses")
                    UnlockBullet("Trading & Education stay 100% free", highlight = false)
                }
            }
        }

        // Provider Selector
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "Choose Mobile Money",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
            )

            ProviderOptionCard(
                provider = PaymentProvider.MTN,
                title = "MTN Mobile Money",
                subtitle = "MoMo · Instant USSD prompt",
                badgeBg = Color(0xFFFFCC00),
                badgeFg = Color(0xFF141208),
                badgeText = "MTN",
                selected = selectedProvider == PaymentProvider.MTN,
                onClick = { onSelectProvider(PaymentProvider.MTN) },
                testTag = "payment_provider_mtn",
            )

            ProviderOptionCard(
                provider = PaymentProvider.AIRTEL,
                title = "Airtel Money",
                subtitle = "Instant mobile money prompt",
                badgeBg = Color(0xFFE60000),
                badgeFg = Color.White,
                badgeText = "airtel",
                selected = selectedProvider == PaymentProvider.AIRTEL,
                onClick = { onSelectProvider(PaymentProvider.AIRTEL) },
                testTag = "payment_provider_airtel",
            )
        }

        // Phone Input
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "${selectedProvider.shortLabel} Phone Number",
                color = BinxWarmWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    color = BinxInputFill,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .height(56.dp)
                        .border(1.dp, BinxSubtleBorder, RoundedCornerShape(12.dp)),
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "+256",
                            color = BinxGoldBright,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = onPhoneChange,
                    placeholder = {
                        Text(
                            text = if (selectedProvider == PaymentProvider.MTN) "0772 123 456" else "0701 123 456",
                            color = BinxMutedText.copy(alpha = 0.65f),
                            fontSize = 15.sp,
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.PhoneAndroid,
                            contentDescription = null,
                            tint = BinxGoldMid,
                            modifier = Modifier.size(20.dp),
                        )
                    },
                    singleLine = true,
                    isError = phoneError != null,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Done,
                    ),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BinxInputFill,
                        unfocusedContainerColor = BinxInputFill,
                        focusedBorderColor = BinxGoldMid,
                        unfocusedBorderColor = BinxSubtleBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = BinxGoldMid,
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("payment_phone_input"),
                )
            }

            if (phoneError != null) {
                Text(
                    text = phoneError,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
        }
    }
}

@Composable
private fun ProviderOptionCard(
    provider: PaymentProvider,
    title: String,
    subtitle: String,
    badgeBg: Color,
    badgeFg: Color,
    badgeText: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    val borderColor = if (selected) BinxGoldMid else BinxSubtleBorder
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (selected) Color(0xFF1A160B) else Color(0xFF100F0C))
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(16.dp),
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 14.dp)
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Provider distinctive mark badge
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(badgeBg),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = badgeText,
                    color = badgeFg,
                    fontSize = if (provider == PaymentProvider.MTN) 14.sp else 13.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = if (provider == PaymentProvider.MTN) 0.8.sp else (-0.2).sp,
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = subtitle,
                    color = BinxMutedText,
                    fontSize = 12.5.sp,
                )
            }

            Icon(
                imageVector = if (selected) Icons.Rounded.RadioButtonChecked
                else Icons.Rounded.RadioButtonUnchecked,
                contentDescription = if (selected) "$title selected" else "Select $title",
                tint = if (selected) BinxGoldBright else BinxMutedText.copy(alpha = 0.6f),
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun UnlockBullet(text: String, highlight: Boolean = true) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.dp),
    ) {
        Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = if (highlight) BinxGoldMid else BinxMutedText,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = text,
            color = if (highlight) BinxWarmWhite else BinxMutedText,
            fontSize = 13.5.sp,
        )
    }
}

@Composable
private fun ProcessingStateContent(
    provider: PaymentProvider,
    phoneDigits: String,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 72.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(BinxCardGradientBrush)
            .border(1.dp, BinxGoldHairline, RoundedCornerShape(24.dp))
            .padding(28.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            CircularProgressIndicator(
                color = BinxGoldBright,
                trackColor = Color(0xFF2B2412),
                strokeWidth = 3.dp,
                modifier = Modifier.size(48.dp),
            )
            Text(
                text = "Confirming ${provider.displayName}",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "Simulated prompt of Sh. 5,000 sent to +256 $phoneDigits.",
                color = BinxMutedText,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun SuccessStateContent(
    provider: PaymentProvider,
    receiptRef: String,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 42.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(BinxCardGradientBrush)
            .border(1.2.dp, BinxGoldMid, RoundedCornerShape(24.dp))
            .padding(24.dp)
            .testTag("payment_success_card"),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(66.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF28200B))
                    .border(1.5.dp, BinxGoldBright, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Unlocked",
                    tint = BinxGoldBright,
                    modifier = Modifier.size(36.dp),
                )
            }
            Text(
                text = "Money Lessons Unlocked",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "All Money lessons and all 8 Phone Money Making guides (including Dropshipping) are now open with no ads.",
                color = BinxMutedText,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(4.dp))
            HorizontalDivider(color = BinxSubtleBorder, thickness = 0.8.dp)

            ReceiptRow("Amount", "Sh. 5,000")
            ReceiptRow("Provider", provider.displayName)
            ReceiptRow("Reference", receiptRef)
            ReceiptRow("Trading & Education", "Always Free")
        }
    }
}

@Composable
private fun ReceiptRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = label, color = BinxMutedText, fontSize = 13.5.sp)
        Text(text = value, color = BinxWarmWhite, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
    }
}
