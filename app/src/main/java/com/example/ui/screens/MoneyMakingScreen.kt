package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MoneyMakingCatalog
import com.example.data.MoneyMethod
import com.example.ui.components.AtmosphereVariant
import com.example.ui.components.BinxCardGradientBrush
import com.example.ui.components.BinxGoldAtmosphere
import com.example.ui.components.BinxGoldBright
import com.example.ui.components.BinxGoldButtonBrush
import com.example.ui.components.BinxGoldHairline
import com.example.ui.components.BinxGoldMid
import com.example.ui.components.BinxMutedText
import com.example.ui.components.BinxWarmWhite

@Composable
fun MoneyMakingScreen(
    moneyUnlocked: Boolean,
    isWideScreen: Boolean,
    onUnlockClick: () -> Unit,
    onMethodClick: (String) -> Unit,
) {
    val methods = MoneyMakingCatalog.methods

    Box(modifier = Modifier.fillMaxSize()) {
        BinxGoldAtmosphere(variant = AtmosphereVariant.LESSON)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("money_making_screen_list"),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "MAKE MONEY",
                            color = BinxGoldMid,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.6.sp,
                        )
                        Surface(
                            color = if (moneyUnlocked) Color(0xFF1F2A18) else Color(0xFF231C0C),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.border(
                                width = 1.dp,
                                color = if (moneyUnlocked) Color(0xFF5FA55A) else BinxGoldMid,
                                shape = RoundedCornerShape(50),
                            ),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = if (moneyUnlocked) Icons.Rounded.Verified else Icons.Rounded.Lock,
                                    contentDescription = null,
                                    tint = if (moneyUnlocked) Color(0xFF8BE284) else BinxGoldBright,
                                    modifier = Modifier.size(13.dp),
                                )
                                Text(
                                    text = if (moneyUnlocked) "UNLOCKED" else MoneyMakingCatalog.UNLOCK_PRICE_LABEL,
                                    color = if (moneyUnlocked) Color(0xFF8BE284) else BinxGoldBright,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                        }
                    }

                    Text(
                        text = "8 Ways with Your Phone",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = BinxWarmWhite,
                    )
                    Text(
                        text = "Uganda edition · Big pictures, 1 short line per step · No Ads",
                        style = MaterialTheme.typography.bodyMedium,
                        color = BinxMutedText,
                    )
                }
            }

            if (!moneyUnlocked) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(BinxCardGradientBrush)
                            .border(1.2.dp, BinxGoldMid, RoundedCornerShape(20.dp))
                            .clickable(onClick = onUnlockClick)
                            .padding(16.dp)
                            .testTag("money_making_unlock_banner"),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(BinxGoldButtonBrush),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LockOpen,
                                    contentDescription = null,
                                    tint = Color(0xFF141106),
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                Text(
                                    text = "Unlock All 8 Ways · 5,000 UGX",
                                    color = Color.White,
                                    fontSize = 15.5.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "MTN & Airtel Money · Also unlocks Money lessons",
                                    color = BinxMutedText,
                                    fontSize = 12.5.sp,
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Unlock for 5,000 UGX",
                                tint = BinxGoldBright,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }

            if (isWideScreen) {
                itemsIndexed(methods.chunked(2)) { rowIndex, pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        pair.forEachIndexed { colIndex, method ->
                            MoneyMethodCard(
                                index = rowIndex * 2 + colIndex + 1,
                                method = method,
                                unlocked = moneyUnlocked,
                                onClick = {
                                    if (moneyUnlocked) onMethodClick(method.id) else onUnlockClick()
                                },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            } else {
                itemsIndexed(methods, key = { _, m -> m.id }) { index, method ->
                    MoneyMethodCard(
                        index = index + 1,
                        method = method,
                        unlocked = moneyUnlocked,
                        onClick = {
                            if (moneyUnlocked) onMethodClick(method.id) else onUnlockClick()
                        },
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun MoneyMethodCard(
    index: Int,
    method: MoneyMethod,
    unlocked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val numLabel = index.toString().padStart(2, '0')
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xFF100F0C))
            .border(
                width = 1.dp,
                color = if (unlocked) BinxGoldHairline else BinxGoldMid.copy(alpha = 0.45f),
                shape = RoundedCornerShape(22.dp),
            )
            .clickable(onClick = onClick)
            .testTag("money_method_card_${method.id}"),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(168.dp),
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
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Black.copy(alpha = 0.25f),
                                    Color.Black.copy(alpha = 0.72f),
                                )
                            )
                        )
                )

                // Top badges
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        color = Color(0xCC0C0B09),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.border(1.dp, BinxGoldMid.copy(alpha = 0.6f), RoundedCornerShape(50)),
                    ) {
                        Text(
                            text = "$numLabel · ${method.shortTag}",
                            color = BinxGoldBright,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }

                    Surface(
                        color = if (unlocked) Color(0xCC1B2B17) else Color(0xE6231B0B),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.border(
                            width = 1.dp,
                            color = if (unlocked) Color(0xFF66B85E) else BinxGoldMid,
                            shape = RoundedCornerShape(50),
                        ),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = if (unlocked) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                                contentDescription = if (unlocked) "Unlocked" else "Locked for 5,000 UGX",
                                tint = if (unlocked) Color(0xFF93E88C) else BinxGoldBright,
                                modifier = Modifier.size(12.dp),
                            )
                            Text(
                                text = if (unlocked) "OPEN" else "5,000 UGX",
                                color = if (unlocked) Color(0xFF93E88C) else BinxGoldBright,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }

                // Title overlaid bottom-left on photo
                Text(
                    text = method.title,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = method.estEarningUgx,
                        color = BinxGoldBright,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = "${method.steps.size} visual steps",
                        color = BinxMutedText,
                        fontSize = 12.sp,
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = if (unlocked) "Open steps" else "Unlock",
                        color = BinxWarmWhite,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = BinxGoldMid,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}
