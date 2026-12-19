package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BinxTrueBlack = Color(0xFF060607)
val BinxCharcoalCard = Color(0xFF100F0C)
val BinxInputFill = Color(0xFF0C0B09)
val BinxGoldDeep = Color(0xFFC08E32)
val BinxGoldMid = Color(0xFFE6BC5E)
val BinxGoldBright = Color(0xFFF6DE94)
val BinxGoldHairline = Color(0xFF5E4A22)
val BinxSubtleBorder = Color(0xFF2D281D)
val BinxMutedText = Color(0xFFA7A092)
val BinxWarmWhite = Color(0xFFF7F4EC)

val BinxGoldGradientBrush = Brush.horizontalGradient(
    colors = listOf(BinxGoldDeep, BinxGoldMid, BinxGoldBright, BinxGoldMid, BinxGoldDeep),
)

val BinxGoldButtonBrush = Brush.horizontalGradient(
    colors = listOf(Color(0xFFC9983A), Color(0xFFF1D07A), Color(0xFFE7BA59), Color(0xFFC7963A)),
)

val BinxGoldTextBrush = Brush.verticalGradient(
    colors = listOf(Color(0xFFF9E6A6), Color(0xFFE5B853), Color(0xFFC49234)),
)

val BinxCardGradientBrush = Brush.verticalGradient(
    colors = listOf(Color(0xFF16140F), Color(0xFF0D0C0A)),
)

enum class AtmosphereVariant {
    SIGN_IN,
    LESSON,
}

@Composable
fun BinxGoldAtmosphere(
    variant: AtmosphereVariant,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.fillMaxSize().background(BinxTrueBlack)) {
        val w = size.width
        val h = size.height

        if (variant == AtmosphereVariant.SIGN_IN) {
            // Top-right warm golden ambient bloom
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF5C4214).copy(alpha = 0.42f), Color.Transparent),
                    center = Offset(w * 0.92f, h * 0.08f),
                    radius = w * 0.72f,
                ),
                center = Offset(w * 0.92f, h * 0.08f),
                radius = w * 0.72f,
            )

            // Dramatic diagonal golden light streak across upper right
            val upperStreak = Path().apply {
                moveTo(w * 0.62f, h * 0.30f)
                quadraticTo(w * 0.85f, h * 0.22f, w * 1.08f, h * 0.14f)
            }
            drawPath(
                path = upperStreak,
                color = BinxGoldBright.copy(alpha = 0.16f),
                style = Stroke(width = 24f, cap = StrokeCap.Round),
            )
            drawPath(
                path = upperStreak,
                color = BinxGoldBright.copy(alpha = 0.65f),
                style = Stroke(width = 3f, cap = StrokeCap.Round),
            )

            // Lower-left gold light whisper
            val lowerStreak = Path().apply {
                moveTo(-w * 0.05f, h * 0.85f)
                quadraticTo(w * 0.10f, h * 0.92f, w * 0.26f, h * 1.01f)
            }
            drawPath(
                path = lowerStreak,
                color = BinxGoldMid.copy(alpha = 0.20f),
                style = Stroke(width = 18f, cap = StrokeCap.Round),
            )
            drawPath(
                path = lowerStreak,
                color = BinxGoldBright.copy(alpha = 0.72f),
                style = Stroke(width = 2.6f, cap = StrokeCap.Round),
            )

            // Subtle fine gold dust particles
            val dust = listOf(
                Triple(0.76f, 0.05f, 1.8f), Triple(0.84f, 0.11f, 2.2f),
                Triple(0.91f, 0.16f, 1.5f), Triple(0.72f, 0.14f, 1.3f),
                Triple(0.82f, 0.22f, 1.9f), Triple(0.69f, 0.25f, 1.4f),
                Triple(0.11f, 0.90f, 1.6f), Triple(0.18f, 0.94f, 1.2f),
                Triple(0.06f, 0.87f, 1.9f), Triple(0.89f, 0.08f, 1.4f),
            )
            dust.forEach { (fx, fy, r) ->
                drawCircle(
                    color = BinxGoldBright.copy(alpha = 0.55f),
                    radius = r.dp.toPx(),
                    center = Offset(w * fx, h * fy),
                )
            }

            // Faint watermarked geometric B on mid-right behind the form
            drawMonogramGeometry(
                cx = w * 0.90f,
                cy = h * 0.44f,
                scale = w * 0.46f,
                brush = Brush.verticalGradient(
                    listOf(BinxGoldMid.copy(alpha = 0.09f), BinxGoldDeep.copy(alpha = 0.02f))
                ),
            )
        } else {
            // Subtle warm halo behind hero illustration on right
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF5A4014).copy(alpha = 0.34f), Color.Transparent),
                    center = Offset(w * 0.78f, h * 0.27f),
                    radius = w * 0.55f,
                ),
                center = Offset(w * 0.78f, h * 0.27f),
                radius = w * 0.55f,
            )

            // Faint golden contour swoops bottom-left and top-right
            for (i in 0..3) {
                val p = Path().apply {
                    moveTo(w * 0.45f, h * (0.14f + i * 0.02f))
                    quadraticTo(w * 0.78f, h * (0.20f + i * 0.02f), w * 1.05f, h * (0.34f + i * 0.025f))
                }
                drawPath(
                    path = p,
                    color = BinxGoldMid.copy(alpha = 0.07f),
                    style = Stroke(width = 1.4f),
                )
            }
            for (i in 0..4) {
                val p = Path().apply {
                    moveTo(-w * 0.05f, h * (0.88f + i * 0.022f))
                    cubicTo(
                        w * 0.14f, h * (0.85f + i * 0.02f),
                        w * 0.22f, h * (0.94f + i * 0.015f),
                        w * 0.40f, h * (1.02f + i * 0.01f),
                    )
                }
                drawPath(
                    path = p,
                    color = BinxGoldMid.copy(alpha = 0.08f),
                    style = Stroke(width = 1.2f),
                )
            }
        }
    }
}

private fun DrawScope.drawMonogramGeometry(
    cx: Float,
    cy: Float,
    scale: Float,
    brush: Brush,
) {
    val s = scale / 200f
    fun pt(x: Float, y: Float) = Offset(cx + (x - 100f) * s, cy + (y - 100f) * s)

    // Left angular bracket <
    val leftBracket = Path().apply {
        moveTo(pt(46f, 60f).x, pt(46f, 60f).y)
        lineTo(pt(18f, 98f).x, pt(18f, 98f).y)
        lineTo(pt(46f, 134f).x, pt(46f, 134f).y)
        lineTo(pt(46f, 121f).x, pt(46f, 121f).y)
        lineTo(pt(29f, 98f).x, pt(29f, 98f).y)
        lineTo(pt(46f, 73f).x, pt(46f, 73f).y)
        close()
    }
    drawPath(leftBracket, brush)

    // Right angular bracket >
    val rightBracket = Path().apply {
        moveTo(pt(154f, 60f).x, pt(154f, 60f).y)
        lineTo(pt(182f, 98f).x, pt(182f, 98f).y)
        lineTo(pt(154f, 134f).x, pt(154f, 134f).y)
        lineTo(pt(154f, 121f).x, pt(154f, 121f).y)
        lineTo(pt(171f, 98f).x, pt(171f, 98f).y)
        lineTo(pt(154f, 73f).x, pt(154f, 73f).y)
        close()
    }
    drawPath(rightBracket, brush)

    // Outer interlocking B ribbon
    val outerB = Path().apply {
        moveTo(pt(55f, 22f).x, pt(55f, 22f).y)
        lineTo(pt(126f, 22f).x, pt(126f, 22f).y)
        cubicTo(
            pt(154f, 22f).x, pt(154f, 22f).y,
            pt(160f, 62f).x, pt(160f, 62f).y,
            pt(130f, 80f).x, pt(130f, 80f).y,
        )
        lineTo(pt(146f, 95f).x, pt(146f, 95f).y)
        cubicTo(
            pt(164f, 112f).x, pt(164f, 112f).y,
            pt(156f, 140f).x, pt(156f, 140f).y,
            pt(134f, 152f).x, pt(134f, 152f).y,
        )
        lineTo(pt(96f, 182f).x, pt(96f, 182f).y)
        lineTo(pt(54f, 148f).x, pt(54f, 148f).y)
        lineTo(pt(70f, 134f).x, pt(70f, 134f).y)
        lineTo(pt(97f, 156f).x, pt(97f, 156f).y)
        lineTo(pt(128f, 130f).x, pt(128f, 130f).y)
        cubicTo(
            pt(136f, 122f).x, pt(136f, 122f).y,
            pt(136f, 108f).x, pt(136f, 108f).y,
            pt(124f, 98f).x, pt(124f, 98f).y,
        )
        lineTo(pt(102f, 80f).x, pt(102f, 80f).y)
        lineTo(pt(124f, 60f).x, pt(124f, 60f).y)
        cubicTo(
            pt(132f, 52f).x, pt(132f, 52f).y,
            pt(128f, 40f).x, pt(128f, 40f).y,
            pt(115f, 40f).x, pt(115f, 40f).y,
        )
        lineTo(pt(68f, 40f).x, pt(68f, 40f).y)
        close()
    }
    drawPath(outerB, brush)

    // Left inner slash spine of B
    val leftSpine = Path().apply {
        moveTo(pt(53f, 55f).x, pt(53f, 55f).y)
        lineTo(pt(71f, 55f).x, pt(71f, 55f).y)
        lineTo(pt(71f, 108f).x, pt(71f, 108f).y)
        lineTo(pt(97f, 78f).x, pt(97f, 78f).y)
        lineTo(pt(97f, 100f).x, pt(97f, 100f).y)
        lineTo(pt(53f, 144f).x, pt(53f, 144f).y)
        close()
    }
    drawPath(leftSpine, brush)

    // Lower diagonal gold cut accent
    val diagSlash = Path().apply {
        moveTo(pt(83f, 126f).x, pt(83f, 126f).y)
        lineTo(pt(112f, 97f).x, pt(112f, 97f).y)
        lineTo(pt(124f, 108f).x, pt(124f, 108f).y)
        lineTo(pt(95f, 137f).x, pt(95f, 137f).y)
        close()
    }
    drawPath(diagSlash, brush)
}

@Composable
fun BinxMonogramEmblem(
    size: Dp = 112.dp,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.size(size)) {
        val brush = Brush.linearGradient(
            colors = listOf(Color(0xFFF6DE94), Color(0xFFDDAE4D), Color(0xFFC38D2F), Color(0xFFF1D484)),
            start = Offset(0f, 0f),
            end = Offset(this.size.width, this.size.height),
        )
        drawMonogramGeometry(
            cx = this.size.width / 2f,
            cy = this.size.height / 2f,
            scale = this.size.minDimension * 0.96f,
            brush = brush,
        )
    }
}

@Composable
fun BinxWordmarkHeader(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.Top) {
            Text(
                text = "BIN",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 0.5.sp,
            )
            Text(
                text = "X",
                color = BinxGoldBright,
                fontSize = 26.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 0.5.sp,
            )
            Box(
                modifier = Modifier
                    .padding(start = 2.dp, top = 4.dp)
                    .size(4.dp)
                    .clip(RoundedCornerShape(50))
                    .background(BinxGoldMid)
            )
        }
        Text(
            text = "M O B I L E   A P P",
            color = BinxGoldMid.copy(alpha = 0.85f),
            fontSize = 8.5.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 1.6.sp,
        )
    }
}

@Composable
fun BinxGoldGradientButton(
    text: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(BinxGoldButtonBrush)
            .clickable(onClick = onClick)
            .padding(horizontal = 22.dp)
            .testTag(testTag),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
            ),
            color = Color(0xFF131006),
            modifier = Modifier.align(Alignment.Center),
        )
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            tint = Color(0xFF131006),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(21.dp),
        )
    }
}

@Composable
fun Start5kHeroArtwork(
    badgeLabel: String = "5K",
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft golden radial glow behind artwork
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFFE5B84B).copy(alpha = 0.30f), Color.Transparent),
                    center = Offset(w * 0.48f, h * 0.45f),
                    radius = w * 0.48f,
                ),
                center = Offset(w * 0.48f, h * 0.45f),
                radius = w * 0.48f,
            )

            // Dashed orbit circle
            drawCircle(
                color = BinxGoldMid.copy(alpha = 0.35f),
                radius = w * 0.40f,
                center = Offset(w * 0.50f, h * 0.52f),
                style = Stroke(
                    width = 1.6f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 9f), 0f),
                ),
            )

            // Rising zigzag trend arrow top-right
            val trendPath = Path().apply {
                moveTo(w * 0.50f, h * 0.30f)
                lineTo(w * 0.61f, h * 0.21f)
                lineTo(w * 0.67f, h * 0.27f)
                lineTo(w * 0.80f, h * 0.14f)
            }
            drawPath(
                path = trendPath,
                brush = Brush.horizontalGradient(listOf(BinxGoldMid, BinxGoldBright)),
                style = Stroke(width = 7f, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )
            val headPath = Path().apply {
                moveTo(w * 0.72f, h * 0.13f)
                lineTo(w * 0.82f, h * 0.12f)
                lineTo(w * 0.80f, h * 0.22f)
                close()
            }
            drawPath(headPath, color = BinxGoldBright)

            // Dark profile verification card on bottom-right
            val cardLeft = w * 0.44f
            val cardTop = h * 0.44f
            val cardW = w * 0.48f
            val cardH = h * 0.36f
            drawRoundRect(
                brush = Brush.linearGradient(
                    listOf(Color(0xFF1D1A12), Color(0xFF0E0D09))
                ),
                topLeft = Offset(cardLeft, cardTop),
                size = Size(cardW, cardH),
                cornerRadius = CornerRadius(18f, 18f),
            )
            drawRoundRect(
                color = BinxGoldMid.copy(alpha = 0.65f),
                topLeft = Offset(cardLeft, cardTop),
                size = Size(cardW, cardH),
                cornerRadius = CornerRadius(18f, 18f),
                style = Stroke(width = 2f),
            )
            // Person avatar inside card
            drawCircle(
                color = BinxGoldMid,
                radius = cardW * 0.10f,
                center = Offset(cardLeft + cardW * 0.24f, cardTop + cardH * 0.36f),
            )
            val shoulders = Path().apply {
                moveTo(cardLeft + cardW * 0.10f, cardTop + cardH * 0.72f)
                quadraticTo(
                    cardLeft + cardW * 0.24f, cardTop + cardH * 0.48f,
                    cardLeft + cardW * 0.38f, cardTop + cardH * 0.72f,
                )
                close()
            }
            drawPath(shoulders, color = BinxGoldMid)
            // Two abstract lines on card
            drawRoundRect(
                color = BinxGoldMid.copy(alpha = 0.48f),
                topLeft = Offset(cardLeft + cardW * 0.48f, cardTop + cardH * 0.34f),
                size = Size(cardW * 0.36f, 6f),
                cornerRadius = CornerRadius(4f, 4f),
            )
            drawRoundRect(
                color = BinxGoldMid.copy(alpha = 0.30f),
                topLeft = Offset(cardLeft + cardW * 0.48f, cardTop + cardH * 0.50f),
                size = Size(cardW * 0.26f, 6f),
                cornerRadius = CornerRadius(4f, 4f),
            )
            // Verified gold checkmark circle badge bottom-right of card
            val badgeCenter = Offset(cardLeft + cardW * 0.80f, cardTop + cardH * 0.92f)
            drawCircle(
                brush = Brush.radialGradient(listOf(BinxGoldBright, BinxGoldDeep)),
                radius = cardW * 0.17f,
                center = badgeCenter,
            )
            drawCircle(
                color = Color(0xFF141106),
                radius = cardW * 0.17f,
                center = badgeCenter,
                style = Stroke(width = 3f),
            )
            val check = Path().apply {
                moveTo(badgeCenter.x - cardW * 0.07f, badgeCenter.y)
                lineTo(badgeCenter.x - cardW * 0.01f, badgeCenter.y + cardW * 0.06f)
                lineTo(badgeCenter.x + cardW * 0.08f, badgeCenter.y - cardW * 0.06f)
            }
            drawPath(
                check,
                color = Color(0xFF141106),
                style = Stroke(width = 3.5f, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )

            // Stacked 3D gold coins on bottom-left
            val coinCx = w * 0.29f
            val coinW = w * 0.34f
            val coinH = h * 0.095f
            for (i in 0..4) {
                val cy = h * (0.76f - i * 0.065f)
                // Side rim
                drawOval(
                    brush = Brush.horizontalGradient(
                        listOf(Color(0xFF8E671F), BinxGoldBright, Color(0xFF7D5919))
                    ),
                    topLeft = Offset(coinCx - coinW / 2f, cy - coinH / 2f + 5f),
                    size = Size(coinW, coinH),
                )
                // Top face
                drawOval(
                    brush = Brush.horizontalGradient(
                        listOf(BinxGoldDeep, BinxGoldBright, BinxGoldMid)
                    ),
                    topLeft = Offset(coinCx - coinW / 2f, cy - coinH / 2f),
                    size = Size(coinW, coinH),
                )
                drawOval(
                    color = Color(0xFF4F380E).copy(alpha = 0.5f),
                    topLeft = Offset(coinCx - coinW / 2f, cy - coinH / 2f),
                    size = Size(coinW, coinH),
                    style = Stroke(width = 1.4f),
                )
            }

            // Large tilted hero "5K" gold coin medallion
            val medalCenter = Offset(w * 0.36f, h * 0.36f)
            val medalR = w * 0.19f
            drawCircle(
                color = Color(0xFF7E5814),
                radius = medalR,
                center = Offset(medalCenter.x + 5f, medalCenter.y + 4f),
            )
            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFFFDECA8), Color(0xFFE6B74E), Color(0xFFAF7B1D)),
                    start = Offset(medalCenter.x - medalR, medalCenter.y - medalR),
                    end = Offset(medalCenter.x + medalR, medalCenter.y + medalR),
                ),
                radius = medalR,
                center = medalCenter,
            )
            drawCircle(
                color = Color(0xFF8A6217).copy(alpha = 0.65f),
                radius = medalR * 0.80f,
                center = medalCenter,
                style = Stroke(width = 2.4f),
            )

            // Delicate golden sparkles
            drawFourPointSparkle(Offset(w * 0.14f, h * 0.24f), 6.dp.toPx())
            drawFourPointSparkle(Offset(w * 0.44f, h * 0.14f), 5.dp.toPx())
            drawFourPointSparkle(Offset(w * 0.87f, h * 0.30f), 6.dp.toPx())
            drawFourPointSparkle(Offset(w * 0.90f, h * 0.46f), 4.dp.toPx())
        }

        // Centered crisp "5K" engraving directly over the medallion coin
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(end = 42.dp, bottom = 46.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = badgeLabel,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF5D400A),
                letterSpacing = (-0.5).sp,
            )
        }
    }
}

fun DrawScope.drawFourPointSparkle(center: Offset, r: Float, color: Color = BinxGoldBright) {
    val p = Path().apply {
        moveTo(center.x, center.y - r)
        quadraticTo(center.x, center.y, center.x + r, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + r)
        quadraticTo(center.x, center.y, center.x - r, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - r)
        close()
    }
    rotate(0f, center) {
        drawPath(p, color = color.copy(alpha = 0.85f))
    }
}

@Composable
fun BinxGoogleIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(18.dp)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = w * 0.21f, cap = StrokeCap.Butt)
        // Blue right + crossbar
        drawArc(
            color = Color(0xFF4285F4),
            startAngle = -15f,
            sweepAngle = 70f,
            useCenter = false,
            style = stroke,
        )
        drawLine(
            color = Color(0xFF4285F4),
            start = Offset(w * 0.50f, h * 0.50f),
            end = Offset(w * 0.94f, h * 0.50f),
            strokeWidth = w * 0.21f,
        )
        // Green bottom
        drawArc(
            color = Color(0xFF34A853),
            startAngle = 55f,
            sweepAngle = 100f,
            useCenter = false,
            style = stroke,
        )
        // Yellow left
        drawArc(
            color = Color(0xFFFBBC05),
            startAngle = 155f,
            sweepAngle = 60f,
            useCenter = false,
            style = stroke,
        )
        // Red top
        drawArc(
            color = Color(0xFFEA4335),
            startAngle = 215f,
            sweepAngle = 100f,
            useCenter = false,
            style = stroke,
        )
    }
}

@Composable
fun BinxAppleIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(18.dp)) {
        val w = size.width
        val h = size.height
        val body = Path().apply {
            moveTo(w * 0.50f, h * 0.30f)
            cubicTo(w * 0.62f, h * 0.20f, w * 0.84f, h * 0.26f, w * 0.86f, h * 0.43f)
            cubicTo(w * 0.74f, h * 0.48f, w * 0.74f, h * 0.63f, w * 0.86f, h * 0.69f)
            cubicTo(w * 0.81f, h * 0.84f, w * 0.69f, h * 0.96f, w * 0.60f, h * 0.93f)
            cubicTo(w * 0.54f, h * 0.91f, w * 0.46f, h * 0.91f, w * 0.40f, h * 0.93f)
            cubicTo(w * 0.30f, h * 0.96f, w * 0.14f, h * 0.80f, w * 0.14f, h * 0.54f)
            cubicTo(w * 0.14f, h * 0.30f, w * 0.34f, h * 0.21f, w * 0.50f, h * 0.30f)
            close()
        }
        drawPath(body, color = Color.White)
        val leaf = Path().apply {
            moveTo(w * 0.50f, h * 0.24f)
            quadraticTo(w * 0.52f, h * 0.08f, w * 0.68f, h * 0.06f)
            quadraticTo(w * 0.67f, h * 0.21f, w * 0.50f, h * 0.24f)
            close()
        }
        drawPath(leaf, color = Color.White)
    }
}
