package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MoneyMethod
import com.example.data.MoneyStep
import com.example.ui.components.AtmosphereVariant
import com.example.ui.components.BinxGoldAtmosphere
import com.example.ui.components.BinxGoldBright
import com.example.ui.components.BinxGoldGradientBrush
import com.example.ui.components.BinxGoldGradientButton
import com.example.ui.components.BinxGoldHairline
import com.example.ui.components.BinxGoldMid
import com.example.ui.components.BinxMutedText
import com.example.ui.components.BinxSubtleBorder
import com.example.ui.components.BinxWarmWhite
import kotlinx.coroutines.launch

@Composable
fun MoneyMethodDetailScreen(
    method: MoneyMethod,
    moneyUnlocked: Boolean,
    onBack: () -> Unit,
    onUnlockClick: () -> Unit,
) {
    val pagerState = rememberPagerState(pageCount = { method.steps.size })
    val scope = rememberCoroutineScope()
    val currentPage = pagerState.currentPage
    val progress = ((currentPage + 1).toFloat() / method.steps.size.coerceAtLeast(1)).coerceIn(0f, 1f)

    Box(modifier = Modifier.fillMaxSize()) {
        BinxGoldAtmosphere(variant = AtmosphereVariant.LESSON)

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
                    .fillMaxSize()
                    .widthIn(max = 520.dp),
            ) {
                Spacer(modifier = Modifier.height(6.dp))

                // Top header bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Surface(
                        color = Color(0xFF13120F),
                        shape = CircleShape,
                        modifier = Modifier.border(1.dp, BinxSubtleBorder, CircleShape),
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("money_detail_back_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = BinxWarmWhite,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = method.title,
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = if (moneyUnlocked) "Step ${currentPage + 1} of ${method.steps.size}" else "Locked · 5,000 UGX",
                            color = BinxGoldBright,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                if (!moneyUnlocked) {
                    LockedMethodBody(
                        method = method,
                        onUnlockClick = onUnlockClick,
                        modifier = Modifier.weight(1f),
                    )
                } else {
                    // Gold progress bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFF231E13)),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress)
                                .height(6.dp)
                                .clip(RoundedCornerShape(50))
                                .background(BinxGoldGradientBrush),
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Swipeable steps: big picture + 1 short line
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .testTag("money_steps_pager"),
                    ) { page ->
                        val step = method.steps[page]
                        MoneyStepPage(
                            step = step,
                            totalSteps = method.steps.size,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Indicator dots
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        method.steps.forEachIndexed { idx, _ ->
                            val active = idx == currentPage
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .height(7.dp)
                                    .width(if (active) 24.dp else 7.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(if (active) BinxGoldBright else Color(0xFF3A3221)),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Bottom controls
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (currentPage > 0) {
                            OutlinedButton(
                                onClick = {
                                    scope.launch { pagerState.animateScrollToPage(currentPage - 1) }
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = BinxWarmWhite),
                                border = androidx.compose.foundation.BorderStroke(1.dp, BinxGoldHairline),
                                modifier = Modifier
                                    .height(54.dp)
                                    .testTag("money_step_prev_button"),
                            ) {
                                Text(
                                    text = "Back",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }

                        BinxGoldGradientButton(
                            text = if (currentPage < method.steps.lastIndex) "Next Step" else "Done",
                            onClick = {
                                if (currentPage < method.steps.lastIndex) {
                                    scope.launch { pagerState.animateScrollToPage(currentPage + 1) }
                                } else {
                                    onBack()
                                }
                            },
                            testTag = "money_step_next_button",
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MoneyStepPage(
    step: MoneyStep,
    totalSteps: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(horizontal = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Surface(
            color = Color(0xFF211A0B),
            shape = RoundedCornerShape(50),
            modifier = Modifier.border(1.dp, BinxGoldMid.copy(alpha = 0.7f), RoundedCornerShape(50)),
        ) {
            Text(
                text = "STEP ${step.number} OF $totalSteps",
                color = BinxGoldBright,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.4.sp,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            )
        }

        // Big visual picture
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(26.dp))
                .border(1.2.dp, BinxGoldHairline, RoundedCornerShape(26.dp)),
        ) {
            Image(
                painter = painterResource(id = step.imageRes),
                contentDescription = "Step ${step.number}: ${step.shortLine}",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.32f)),
                            startY = 260f,
                        )
                    )
            )
        }

        // Exactly 1 short crisp line below the big picture
        Text(
            text = step.shortLine,
            color = BinxWarmWhite,
            fontSize = 22.sp,
            lineHeight = 29.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .testTag("money_step_line_${step.number}"),
        )
    }
}

@Composable
private fun LockedMethodBody(
    method: MoneyMethod,
    onUnlockClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, BinxGoldMid.copy(alpha = 0.6f), RoundedCornerShape(24.dp)),
        ) {
            Image(
                painter = painterResource(id = method.coverRes),
                contentDescription = method.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.65f)),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color(0xE6231B0B))
                        .border(1.5.dp, BinxGoldBright, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "Locked",
                        tint = BinxGoldBright,
                        modifier = Modifier.size(30.dp),
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "${method.title} is locked",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Unlock all 8 Uganda phone guides & Money lessons for 5,000 UGX.",
            color = BinxMutedText,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(24.dp))
        BinxGoldGradientButton(
            text = "Unlock for 5,000 UGX",
            onClick = onUnlockClick,
            testTag = "money_detail_unlock_button",
        )
    }
}
