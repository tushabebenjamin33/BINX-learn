package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LaptopMac
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.TrackChanges
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Binx5kLesson
import com.example.data.BinxStepItem
import com.example.data.Start5kCurriculum
import com.example.data.StepIconType
import com.example.ui.components.AtmosphereVariant
import com.example.ui.components.BinxCardGradientBrush
import com.example.ui.components.BinxGoldAtmosphere
import com.example.ui.components.BinxGoldBright
import com.example.ui.components.BinxGoldDeep
import com.example.ui.components.BinxGoldGradientButton
import com.example.ui.components.BinxGoldHairline
import com.example.ui.components.BinxGoldMid
import com.example.ui.components.BinxGoldTextBrush
import com.example.ui.components.BinxMutedText
import com.example.ui.components.BinxSubtleBorder
import com.example.ui.components.BinxWarmWhite
import com.example.ui.components.BinxWordmarkHeader
import com.example.ui.components.Start5kHeroArtwork
import com.example.ui.components.drawFourPointSparkle

@Composable
fun Start5kLessonScreen(
    lessonIndex: Int,
    onLessonIndexChange: (Int) -> Unit,
    onClose: () -> Unit,
    onSaveForLater: () -> Unit,
    onCompleteFlow: () -> Unit,
    moneyUnlocked: Boolean = true,
    onUnlockMoney: () -> Unit = {},
) {
    val safeIndex = lessonIndex.coerceIn(0, Start5kCurriculum.lessons.lastIndex)
    val lesson = Start5kCurriculum.lessons[safeIndex]
    val targetProgress = (safeIndex + 1).toFloat() / lesson.total.toFloat()
    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(durationMillis = 320),
        label = "lesson_progress",
    )
    var expandedStep by remember(safeIndex) { mutableStateOf<Int?>(null) }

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
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                Spacer(modifier = Modifier.height(6.dp))

                // Top header: BINX MOBILE APP wordmark + circular close X
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BinxWordmarkHeader()
                    Surface(
                        color = Color(0xFF13120F),
                        shape = CircleShape,
                        modifier = Modifier.border(
                            width = 1.dp,
                            color = BinxSubtleBorder,
                            shape = CircleShape,
                        ),
                    ) {
                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.testTag("lesson_close_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Close lesson and open dashboard",
                                tint = BinxWarmWhite,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // LESSON label + glowing gold progress bar + "1 of 6"
                Text(
                    text = "LESSON",
                    color = BinxMutedText,
                    fontSize = 11.sp,
                    letterSpacing = 1.6.sp,
                    fontWeight = FontWeight.Medium,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    GoldProgressBar(
                        progress = animatedProgress,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "${safeIndex + 1} of ${lesson.total}",
                        color = BinxMutedText,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                AnimatedContent(
                    targetState = lesson,
                    transitionSpec = { fadeIn(tween(220)) togetherWith fadeOut(tween(180)) },
                    label = "lesson_body",
                ) { currentLesson ->
                    Column(modifier = Modifier.fillMaxWidth()) {
                        // Lesson X gold-outlined badge pill
                        Surface(
                            color = Color(0xFF12100B),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.border(
                                width = 1.dp,
                                color = BinxGoldHairline,
                                shape = RoundedCornerShape(50),
                            ),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.School,
                                    contentDescription = null,
                                    tint = BinxGoldMid,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = currentLesson.badgeLabel,
                                    color = BinxGoldBright,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Split Hero: Headline left + 3D gold 5K coins artwork right
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1.1f)) {
                                Text(
                                    text = currentLesson.headlineTop,
                                    color = Color.White,
                                    fontSize = 38.sp,
                                    fontWeight = FontWeight.Bold,
                                    lineHeight = 42.sp,
                                    letterSpacing = (-0.8).sp,
                                )
                                Text(
                                    text = currentLesson.headlineGold,
                                    style = TextStyle(
                                        brush = BinxGoldTextBrush,
                                        fontSize = 52.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        lineHeight = 54.sp,
                                        letterSpacing = (-1.2).sp,
                                    ),
                                )
                                // Hand-drawn glowing gold underline sweep
                                Canvas(
                                    modifier = Modifier
                                        .width(96.dp)
                                        .height(10.dp),
                                ) {
                                    val sweep = Path().apply {
                                        moveTo(0f, size.height * 0.72f)
                                        quadraticTo(
                                            size.width * 0.45f,
                                            0f,
                                            size.width,
                                            size.height * 0.35f,
                                        )
                                    }
                                    drawPath(
                                        path = sweep,
                                        brush = Brush.horizontalGradient(
                                            listOf(BinxGoldBright, BinxGoldMid, BinxGoldDeep.copy(alpha = 0.25f))
                                        ),
                                        style = Stroke(width = 4.5f, cap = StrokeCap.Round),
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = buildAnnotatedString {
                                        withStyle(SpanStyle(color = BinxMutedText)) {
                                            append(currentLesson.subtitlePrefix)
                                        }
                                        withStyle(
                                            SpanStyle(
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                            )
                                        ) {
                                            append(currentLesson.subtitleBold)
                                        }
                                        append("\n")
                                        withStyle(SpanStyle(color = BinxMutedText)) {
                                            append(currentLesson.subtitleSecondLine)
                                        }
                                    },
                                    fontSize = 15.sp,
                                    lineHeight = 22.sp,
                                )
                            }

                            Start5kHeroArtwork(
                                badgeLabel = currentLesson.artBadge,
                                modifier = Modifier
                                    .width(152.dp)
                                    .height(164.dp),
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // 3-stat mini strip
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            LessonStatChip(
                                icon = Icons.Outlined.Schedule,
                                value = currentLesson.readTime,
                                caption = "read",
                                modifier = Modifier.weight(1f),
                            )
                            LessonStatChip(
                                icon = Icons.Outlined.BarChart,
                                value = currentLesson.levelLabel,
                                caption = "level",
                                modifier = Modifier.weight(1f),
                            )
                            LessonStatChip(
                                icon = Icons.Outlined.TrackChanges,
                                value = "Goal",
                                caption = currentLesson.goalValue,
                                modifier = Modifier.weight(1f),
                            )
                        }

                        Spacer(modifier = Modifier.height(22.dp))

                        // "What you'll do" section header + hairline divider
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "What you'll do",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                            )
                            HorizontalDivider(
                                modifier = Modifier.weight(1f),
                                thickness = 1.dp,
                                color = BinxSubtleBorder,
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // 3 Numbered Step Cards
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            currentLesson.steps.forEach { step ->
                                NumberedActionCard(
                                    step = step,
                                    expanded = expandedStep == step.number,
                                    onClick = {
                                        expandedStep = if (expandedStep == step.number) null else step.number
                                    },
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Quote banner card with subtle sparkles
                        QuoteInspirationCard(lesson = currentLesson)

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            // Bottom pinned CTA button + Save for later
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(top = 6.dp, bottom = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                BinxGoldGradientButton(
                    text = when {
                        !moneyUnlocked && safeIndex == 0 -> "Unlock Sh. 5,000"
                        safeIndex < Start5kCurriculum.lessons.lastIndex -> "Next"
                        else -> "Open Dashboard"
                    },
                    onClick = {
                        when {
                            !moneyUnlocked -> onUnlockMoney()
                            safeIndex < Start5kCurriculum.lessons.lastIndex -> onLessonIndexChange(safeIndex + 1)
                            else -> onCompleteFlow()
                        }
                    },
                    testTag = "lesson_next_button",
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onSaveForLater)
                        .padding(horizontal = 20.dp, vertical = 10.dp)
                        .testTag("lesson_save_for_later"),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Save for later",
                        color = BinxMutedText,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        textDecoration = TextDecoration.Underline,
                    )
                }
            }
        }
    }
}

@Composable
private fun GoldProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    val clamped = progress.coerceIn(0.05f, 1f)
    Canvas(
        modifier = modifier
            .height(14.dp)
            .testTag("lesson_progress_bar"),
    ) {
        val cy = size.height / 2f
        val barH = 4.dp.toPx()
        // Track
        drawLine(
            color = Color(0xFF282520),
            start = Offset(0f, cy),
            end = Offset(size.width, cy),
            strokeWidth = barH,
            cap = StrokeCap.Round,
        )
        val fillEnd = size.width * clamped
        // Active glowing gradient fill
        drawLine(
            brush = Brush.horizontalGradient(listOf(BinxGoldDeep, BinxGoldMid, BinxGoldBright)),
            start = Offset(0f, cy),
            end = Offset(fillEnd, cy),
            strokeWidth = barH,
            cap = StrokeCap.Round,
        )
        // Soft halo behind active thumb dot
        drawCircle(
            color = BinxGoldBright.copy(alpha = 0.28f),
            radius = 7.dp.toPx(),
            center = Offset(fillEnd, cy),
        )
        drawCircle(
            color = BinxGoldBright,
            radius = 3.5.dp.toPx(),
            center = Offset(fillEnd, cy),
        )
    }
}

@Composable
private fun LessonStatChip(
    icon: ImageVector,
    value: String,
    caption: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = Color(0xFF11100C),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier.border(
            width = 1.dp,
            color = BinxSubtleBorder,
            shape = RoundedCornerShape(14.dp),
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = BinxGoldMid,
                modifier = Modifier.size(20.dp),
            )
            Column {
                Text(
                    text = value,
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                )
                Text(
                    text = caption,
                    color = BinxMutedText,
                    fontSize = 11.sp,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun NumberedActionCard(
    step: BinxStepItem,
    expanded: Boolean,
    onClick: () -> Unit,
) {
    val iconVector = when (step.iconType) {
        StepIconType.LIGHTBULB -> Icons.Outlined.Lightbulb
        StepIconType.LAPTOP_PLAY -> Icons.Outlined.LaptopMac
        StepIconType.PEOPLE -> Icons.Outlined.Groups
        StepIconType.TARGET -> Icons.Outlined.TrackChanges
        StepIconType.WALLET -> Icons.Outlined.AccountBalanceWallet
        StepIconType.CHART -> Icons.AutoMirrored.Outlined.TrendingUp
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(BinxCardGradientBrush)
            .border(
                width = 1.dp,
                color = if (expanded) BinxGoldMid.copy(alpha = 0.65f) else BinxSubtleBorder,
                shape = RoundedCornerShape(16.dp),
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 14.dp)
            .testTag("step_card_${step.number}"),
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Circled gold step number
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .border(1.2.dp, BinxGoldMid, CircleShape)
                        .background(Color(0xFF17130A)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = step.number.toString(),
                        color = BinxGoldBright,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                // Glowing gold outlined icon
                Icon(
                    imageVector = iconVector,
                    contentDescription = null,
                    tint = BinxGoldBright,
                    modifier = Modifier.size(32.dp),
                )

                // Title & description
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = step.title,
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = step.description,
                        color = BinxMutedText,
                        fontSize = 12.5.sp,
                        lineHeight = 17.sp,
                    )
                }

                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = "Expand tip",
                    tint = BinxMutedText.copy(alpha = 0.7f),
                    modifier = Modifier.size(22.dp),
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column {
                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = BinxGoldHairline.copy(alpha = 0.55f), thickness = 0.8.dp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = step.detailTip,
                        color = BinxGoldBright.copy(alpha = 0.92f),
                        fontSize = 12.5.sp,
                        lineHeight = 18.sp,
                    )
                }
            }
        }
    }
}

@Composable
private fun QuoteInspirationCard(lesson: Binx5kLesson) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF13110C), Color(0xFF19150B), Color(0xFF100E0A))
                )
            )
            .border(
                width = 1.dp,
                color = BinxGoldHairline.copy(alpha = 0.7f),
                shape = RoundedCornerShape(16.dp),
            ),
    ) {
        // Subtle right-side sparkles & ascending swoop
        Canvas(
            modifier = Modifier
                .matchParentSize()
                .clip(RoundedCornerShape(16.dp)),
        ) {
            val w = size.width
            val h = size.height
            val swoop = Path().apply {
                moveTo(w * 0.62f, h * 0.98f)
                quadraticTo(w * 0.80f, h * 0.70f, w * 0.98f, h * 0.25f)
            }
            drawPath(
                path = swoop,
                color = BinxGoldMid.copy(alpha = 0.14f),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round),
            )
            drawFourPointSparkle(Offset(w * 0.78f, h * 0.58f), 4.5.dp.toPx())
            drawFourPointSparkle(Offset(w * 0.85f, h * 0.42f), 3.5.dp.toPx())
            drawFourPointSparkle(Offset(w * 0.91f, h * 0.62f), 3.dp.toPx())
            drawFourPointSparkle(Offset(w * 0.82f, h * 0.74f), 2.5.dp.toPx())
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.Outlined.FormatQuote,
                contentDescription = null,
                tint = BinxGoldMid,
                modifier = Modifier.size(22.dp),
            )
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = BinxWarmWhite.copy(alpha = 0.92f))) {
                        append(lesson.quoteLead)
                        append("\n")
                        append(lesson.quoteSecondLine)
                    }
                    withStyle(
                        SpanStyle(
                            color = BinxGoldBright,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.SemiBold,
                        )
                    ) {
                        append(lesson.quoteHighlight)
                    }
                },
                fontSize = 14.5.sp,
                lineHeight = 21.sp,
            )
        }
    }
}
