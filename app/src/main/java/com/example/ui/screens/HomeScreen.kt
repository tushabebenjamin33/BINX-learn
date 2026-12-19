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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Course
import com.example.data.CourseCatalog
import com.example.data.CourseCategory
import com.example.data.CourseEnrollment
import com.example.data.MoneyMakingCatalog
import com.example.data.MoneyMethod
import com.example.data.UserProfile
import com.example.ui.components.CourseCard
import com.example.ui.components.StreakXpStrip

@Composable
fun HomeScreen(
    profile: UserProfile?,
    enrollments: Map<String, CourseEnrollment>,
    onCourseClick: (String) -> Unit,
    onContinueLesson: (String, String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onExploreClick: () -> Unit,
    isWideScreen: Boolean,
    moneyUnlocked: Boolean = false,
    onUnlockMoney: () -> Unit = {},
    onEarnClick: () -> Unit = {},
    onMoneyMethodClick: (String) -> Unit = {},
) {
    var activeCategory by remember { mutableStateOf<CourseCategory?>(null) }

    val firstName = (profile?.displayName ?: "Learner")
        .trim()
        .substringBefore(" ")
        .ifEmpty { "Learner" }

    val activeEnrollment = remember(enrollments) {
        enrollments.values
            .filter { it.enrolled && it.progressPercent < 100L }
            .maxByOrNull { it.updatedAt.seconds }
            ?: enrollments.values.filter { it.enrolled }.maxByOrNull { it.updatedAt.seconds }
    }
    val heroCourse = activeEnrollment?.let { CourseCatalog.findById(it.courseId) }
        ?: CourseCatalog.allCourses.first()
    val heroLesson = remember(heroCourse, activeEnrollment) {
        val completed = activeEnrollment?.completedLessonIds.orEmpty().toSet()
        heroCourse.allLessons.firstOrNull { it.id !in completed } ?: heroCourse.allLessons.first()
    }

    val filteredCourses = remember(activeCategory) {
        if (activeCategory == null) CourseCatalog.allCourses
        else CourseCatalog.allCourses.filter { it.category == activeCategory }
    }

    val totalLessonsCompleted = remember(enrollments) {
        enrollments.values.sumOf { it.completedLessonIds.size }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen_list"),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "BINX",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                                shape = RoundedCornerShape(50),
                            ),
                        ) {
                            Text(
                                text = "NO ADS",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                            )
                        }
                    }
                    StreakXpStrip(
                        streakDays = profile?.streakDays ?: 0L,
                        totalXp = profile?.totalXp ?: 0L,
                    )
                }
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Welcome back,",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = firstName,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }

        // Hero Continue Learning Card
        item {
            ContinueHeroCard(
                course = heroCourse,
                lessonTitle = heroLesson.title,
                progressPercent = (activeEnrollment?.progressPercent ?: 0L).toInt(),
                hasStarted = activeEnrollment?.enrolled == true,
                onContinue = { onContinueLesson(heroCourse.id, heroLesson.id) },
                onOpenCourse = { onCourseClick(heroCourse.id) },
            )
        }

        // Money Lessons Sh. 5,000 Unlock Banner
        if (!moneyUnlocked) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(20.dp),
                        )
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(onClick = onUnlockMoney)
                        .testTag("home_unlock_money_banner"),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.size(44.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.LockOpen,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = "Unlock Money · Sh. 5,000",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            Text(
                                text = "MTN & Airtel Money · Trading & Education stay free",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Open payment screen",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }

        // Daily Snapshot Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                MiniProgressCard(
                    label = "Daily Goal",
                    value = "${profile?.dailyGoalMinutes ?: 15} min",
                    hint = if ((profile?.streakDays ?: 0L) > 0L) "Streak active" else "Start today",
                    modifier = Modifier.weight(1f),
                )
                MiniProgressCard(
                    label = "Lessons Done",
                    value = totalLessonsCompleted.toString(),
                    hint = "Trading & Edu Free",
                    modifier = Modifier.weight(1f),
                )
            }
        }

        // Make Money with Your Phone (8 Ways, locked for 5,000 UGX)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Make Money · 8 Ways",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "Dropshipping & phone guides · Uganda",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Surface(
                        color = Color.Transparent,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable(onClick = onEarnClick)
                            .testTag("home_earn_see_all_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "See all",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(MoneyMakingCatalog.methods, key = { it.id }) { method ->
                        HomeMoneyMethodTile(
                            method = method,
                            unlocked = moneyUnlocked,
                            onClick = {
                                if (moneyUnlocked) onMoneyMethodClick(method.id) else onUnlockMoney()
                            },
                        )
                    }
                }
            }
        }

        // Category Filter Row
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.featured_courses),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Surface(
                        color = Color.Transparent,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable(onClick = onExploreClick)
                            .testTag("home_see_all_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "See all",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = activeCategory == null,
                            onClick = { activeCategory = null },
                            label = { Text("All") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("home_filter_all"),
                        )
                    }
                    items(CourseCategory.entries) { category ->
                        FilterChip(
                            selected = activeCategory == category,
                            onClick = {
                                activeCategory = if (activeCategory == category) null else category
                            },
                            label = { Text(category.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("home_filter_${category.name.lowercase()}"),
                        )
                    }
                }
            }
        }

        // Responsive 2-column rows on tablets, clean vertical stack on phones
        if (isWideScreen) {
            items(filteredCourses.chunked(2)) { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    pair.forEach { course ->
                        CourseCard(
                            course = course,
                            enrollment = enrollments[course.id],
                            onClick = { onCourseClick(course.id) },
                            onBookmarkToggle = { onBookmarkToggle(course.id) },
                            isLocked = course.isPaid && !moneyUnlocked,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        } else {
            items(filteredCourses, key = { it.id }) { course ->
                CourseCard(
                    course = course,
                    enrollment = enrollments[course.id],
                    onClick = { onCourseClick(course.id) },
                    onBookmarkToggle = { onBookmarkToggle(course.id) },
                    isLocked = course.isPaid && !moneyUnlocked,
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun ContinueHeroCard(
    course: Course,
    lessonTitle: String,
    progressPercent: Int,
    hasStarted: Boolean,
    onContinue: () -> Unit,
    onOpenCourse: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                shape = RoundedCornerShape(28.dp),
            )
            .clickable(onClick = onOpenCourse)
            .testTag("continue_hero_card"),
    ) {
        Image(
            painter = painterResource(id = if (hasStarted) course.coverRes else R.drawable.img_hero_money),
            contentDescription = "Start with 5K hero background",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(228.dp),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(228.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Black.copy(alpha = 0.48f),
                            Color(0xFF141108).copy(alpha = 0.90f),
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(224.dp)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(50),
                ) {
                    Text(
                        text = if (hasStarted) stringResource(R.string.continue_learning) else "Start with 5K",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    )
                }
                Text(
                    text = "${course.lessonCount} lessons · ${course.durationLabel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.85f),
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = course.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = if (hasStarted) "Up next: $lessonTitle" else course.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    LinearProgressIndicator(
                        progress = { (progressPercent / 100f).coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = Color.White.copy(alpha = 0.25f),
                    )
                    Text(
                        text = if (hasStarted) "$progressPercent% complete" else "Free interactive course",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.88f),
                    )
                }
                Button(
                    onClick = onContinue,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_continue_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (hasStarted) "Resume" else "Start",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniProgressCard(
    label: String,
    value: String,
    hint: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(20.dp),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "$label · $hint",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun HomeMoneyMethodTile(
    method: MoneyMethod,
    unlocked: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .width(196.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF100F0C))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                shape = RoundedCornerShape(20.dp),
            )
            .clickable(onClick = onClick)
            .testTag("home_money_method_${method.id}"),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp),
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
                                listOf(Color.Black.copy(alpha = 0.15f), Color.Black.copy(alpha = 0.72f))
                            )
                        )
                )
                Surface(
                    color = if (unlocked) Color(0xCC1B2B17) else Color(0xE6231B0B),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .border(
                            width = 1.dp,
                            color = if (unlocked) Color(0xFF66B85E) else MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(50),
                        ),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Icon(
                            imageVector = if (unlocked) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                            contentDescription = if (unlocked) "Unlocked" else "Locked for 5,000 UGX",
                            tint = if (unlocked) Color(0xFF93E88C) else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(11.dp),
                        )
                        Text(
                            text = if (unlocked) "OPEN" else "5,000 UGX",
                            color = if (unlocked) Color(0xFF93E88C) else MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        )
                    }
                }
            }
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = method.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${method.steps.size} picture steps · ${method.shortTag}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
