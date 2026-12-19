package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import com.example.data.CourseCatalog
import com.example.data.CourseEnrollment
import com.example.data.LessonNote
import com.example.data.MoneyMakingCatalog
import com.example.data.QuizResult
import com.example.data.UserProfile
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.MoneyMakingScreen
import com.example.ui.screens.MoneyMethodDetailScreen
import com.example.ui.screens.PaymentScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.Start5kLessonScreen
import com.example.ui.screens.WelcomeBackScreen
import com.example.ui.theme.BinxLearnTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AllScreensRenderTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val sampleProfile = UserProfile(
        id = "u1",
        userId = "u1",
        displayName = "Maya Learner",
        dailyGoalMinutes = 15L,
        totalXp = 120L,
        streakDays = 3L,
        lastStudyDate = "2026-12-18",
        themeMode = "dark",
    )

    private val sampleCourse = CourseCatalog.allCourses.first()
    private val sampleEnrollment = CourseEnrollment(
        id = sampleCourse.id,
        courseId = sampleCourse.id,
        enrolled = true,
        bookmarked = true,
        completedLessonIds = listOf(sampleCourse.allLessons.first().id),
        progressPercent = 25L,
        lastLessonId = sampleCourse.allLessons.first().id,
    )
    private val sampleEnrollments = mapOf(sampleCourse.id to sampleEnrollment)
    private val sampleNotes = listOf(
        LessonNote(
            id = "n1",
            courseId = sampleCourse.id,
            lessonId = sampleCourse.allLessons.first().id,
            courseTitle = sampleCourse.title,
            lessonTitle = sampleCourse.allLessons.first().title,
            content = "Keep half liquid as a safety cushion.",
        )
    )
    private val sampleResults = listOf(
        QuizResult(
            id = "r1",
            courseId = sampleCourse.id,
            courseTitle = sampleCourse.title,
            score = 3L,
            totalQuestions = 3L,
            xpEarned = 85L,
        )
    )

    @Test
    fun homeScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                HomeScreen(
                    profile = sampleProfile,
                    enrollments = sampleEnrollments,
                    onCourseClick = {},
                    onContinueLesson = { _, _ -> },
                    onBookmarkToggle = {},
                    onExploreClick = {},
                    isWideScreen = false,
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun exploreScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                ExploreScreen(
                    searchQuery = "",
                    selectedCategory = null,
                    selectedDifficulty = null,
                    enrollments = sampleEnrollments,
                    onSearchQueryChange = {},
                    onSelectCategory = {},
                    onSelectDifficulty = {},
                    onClearFilters = {},
                    onCourseClick = {},
                    onBookmarkToggle = {},
                    isWideScreen = false,
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun libraryScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                LibraryScreen(
                    enrollments = sampleEnrollments,
                    notes = sampleNotes,
                    onCourseClick = {},
                    onNoteClick = { _, _ -> },
                    onDeleteNote = {},
                    onBookmarkToggle = {},
                    onExploreClick = {},
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun profileScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                ProfileScreen(
                    profile = sampleProfile,
                    userEmail = "maya@example.com",
                    enrollments = sampleEnrollments,
                    quizResults = sampleResults,
                    onUpdateDailyGoal = {},
                    onUpdateThemeMode = {},
                    onUpdateDisplayName = { _, _ -> },
                    onResetProgress = {},
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun courseDetailScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                CourseDetailScreen(
                    course = sampleCourse,
                    enrollment = sampleEnrollment,
                    nextLesson = sampleCourse.allLessons[1],
                    onBack = {},
                    onBookmarkToggle = {},
                    onOpenLesson = {},
                    onOpenQuiz = {},
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun lessonScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                LessonScreen(
                    course = sampleCourse,
                    lesson = sampleCourse.allLessons.first(),
                    isCompleted = true,
                    existingNote = sampleNotes.first(),
                    isSavingNote = false,
                    onBack = {},
                    onMarkComplete = {},
                    onOpenLesson = {},
                    onOpenQuiz = {},
                    onSaveNote = {},
                    onDeleteNote = {},
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun quizScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                QuizScreen(
                    course = sampleCourse,
                    isSavingQuiz = false,
                    onBack = {},
                    onSaveAndFinish = { _, _ -> },
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun welcomeBackScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                WelcomeBackScreen(
                    onSignInSuccess = { _, _ -> },
                    onSocialSignIn = {},
                    onForgotPasswordMessage = {},
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun start5kLessonScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                Start5kLessonScreen(
                    lessonIndex = 0,
                    onLessonIndexChange = {},
                    onClose = {},
                    onSaveForLater = {},
                    onCompleteFlow = {},
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun paymentScreenRenders() {
        composeRule.setContent {
            BinxLearnTheme {
                PaymentScreen(
                    alreadyUnlocked = false,
                    existingProvider = null,
                    existingRef = null,
                    onBack = {},
                    onConfirmUnlock = { _, _ -> "BX-123456" },
                    onContinueToMoneyLessons = {},
                )
            }
        }
        composeRule.waitForIdle()
    }

    @Test
    fun moneyMakingScreenRendersAllEightLocked() {
        org.junit.Assert.assertEquals(8, MoneyMakingCatalog.methods.size)
        composeRule.setContent {
            BinxLearnTheme {
                MoneyMakingScreen(
                    moneyUnlocked = false,
                    isWideScreen = false,
                    onUnlockClick = {},
                    onMethodClick = {},
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText("8 Ways with Your Phone").assertIsDisplayed()
        composeRule.onNodeWithText("Unlock All 8 Ways · 5,000 UGX").assertIsDisplayed()
        composeRule.onNodeWithText("Dropshipping").assertIsDisplayed()
    }

    @Test
    fun moneyMethodDetailScreenShowsStepImageAndShortLine() {
        val dropshipping = MoneyMakingCatalog.findById("dropshipping")!!
        composeRule.setContent {
            BinxLearnTheme {
                MoneyMethodDetailScreen(
                    method = dropshipping,
                    moneyUnlocked = true,
                    onBack = {},
                    onUnlockClick = {},
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Dropshipping").assertIsDisplayed()
        composeRule.onNodeWithText("STEP 1 OF 4").assertIsDisplayed()
        composeRule.onNodeWithTag("money_step_line_1").assertIsDisplayed()
        composeRule.onNodeWithText(dropshipping.steps.first().shortLine).assertIsDisplayed()
    }
}
