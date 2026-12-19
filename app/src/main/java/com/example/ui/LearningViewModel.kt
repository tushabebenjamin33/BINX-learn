package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.Course
import com.example.data.CourseCatalog
import com.example.data.CourseCategory
import com.example.data.CourseDifficulty
import com.example.data.CourseEnrollment
import com.example.data.Lesson
import com.example.data.LessonNote
import com.example.data.QuizResult
import com.example.data.SampleLearningData
import com.example.data.ThemePreference
import com.example.data.UserProfile
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

enum class PaymentProvider(val displayName: String, val shortLabel: String) {
    MTN("MTN Mobile Money", "MTN"),
    AIRTEL("Airtel Money", "Airtel"),
}

class LearningViewModel : ViewModel() {

    private val _events = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val events: SharedFlow<String> = _events.asSharedFlow()

    private val _profile = MutableStateFlow(SampleLearningData.initialProfile)
    val profile: StateFlow<UserProfile> = _profile.asStateFlow()

    private val _enrollments = MutableStateFlow(SampleLearningData.initialEnrollments)
    val enrollments: StateFlow<Map<String, CourseEnrollment>> = _enrollments.asStateFlow()

    private val _notes = MutableStateFlow(SampleLearningData.initialNotes)
    val notes: StateFlow<List<LessonNote>> = _notes.asStateFlow()

    private val _quizResults = MutableStateFlow(SampleLearningData.initialQuizResults)
    val quizResults: StateFlow<List<QuizResult>> = _quizResults.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<CourseCategory?>(null)
    val selectedCategory: StateFlow<CourseCategory?> = _selectedCategory.asStateFlow()

    private val _selectedDifficulty = MutableStateFlow<CourseDifficulty?>(null)
    val selectedDifficulty: StateFlow<CourseDifficulty?> = _selectedDifficulty.asStateFlow()

    private val _isSavingNote = MutableStateFlow(false)
    val isSavingNote: StateFlow<Boolean> = _isSavingNote.asStateFlow()

    private val _isSavingQuiz = MutableStateFlow(false)
    val isSavingQuiz: StateFlow<Boolean> = _isSavingQuiz.asStateFlow()

    private val _userEmail = MutableStateFlow("alex.rivera@binx.app")
    val userEmail: StateFlow<String> = _userEmail.asStateFlow()

    private val _lesson5kIndex = MutableStateFlow(0)
    val lesson5kIndex: StateFlow<Int> = _lesson5kIndex.asStateFlow()

    private val _moneyUnlocked = MutableStateFlow(false)
    val moneyUnlocked: StateFlow<Boolean> = _moneyUnlocked.asStateFlow()

    private val _lastPaymentProvider = MutableStateFlow<PaymentProvider?>(null)
    val lastPaymentProvider: StateFlow<PaymentProvider?> = _lastPaymentProvider.asStateFlow()

    private val _lastPaymentRef = MutableStateFlow<String?>(null)
    val lastPaymentRef: StateFlow<String?> = _lastPaymentRef.asStateFlow()

    fun unlockMoneyLessons(provider: PaymentProvider, phoneDigits: String): String {
        val ref = "BX-${(100000..999999).random()}"
        _moneyUnlocked.value = true
        _lastPaymentProvider.value = provider
        _lastPaymentRef.value = ref
        _events.tryEmit("Money lessons unlocked via ${provider.shortLabel} (Sh. 5,000)")
        return ref
    }

    fun signInLocal(email: String, displayName: String? = null) {
        val cleanEmail = email.trim().ifEmpty { "alex.rivera@binx.app" }
        _userEmail.value = cleanEmail
        val inferredName = displayName?.trim()?.takeIf { it.isNotEmpty() }
            ?: cleanEmail.substringBefore("@").replace(".", " ")
                .split(" ")
                .filter { it.isNotBlank() }
                .joinToString(" ") { part ->
                    part.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
                }
                .ifEmpty { "Alex Rivera" }
        _profile.update { it.copy(displayName = inferredName) }
    }

    fun setLesson5kIndex(index: Int) {
        _lesson5kIndex.value = index.coerceIn(0, 5)
    }

    fun save5kForLater() {
        _enrollments.update { current ->
            val existing = current["start_with_5k"] ?: CourseEnrollment(
                id = "start_with_5k",
                courseId = "start_with_5k",
            )
            current + ("start_with_5k" to existing.copy(enrolled = true, bookmarked = true))
        }
        _events.tryEmit("Saved Start with 5k for later")
    }

    fun complete5kFlow() {
        _enrollments.update { current ->
            val existing = current["start_with_5k"] ?: CourseEnrollment(
                id = "start_with_5k",
                courseId = "start_with_5k",
            )
            current + ("start_with_5k" to existing.copy(
                enrolled = true,
                completedLessonIds = listOf("s5k_l1", "s5k_l2", "s5k_l3", "s5k_l4"),
                progressPercent = 100L,
            ))
        }
        awardXpAndBumpStreak(120L)
        _events.tryEmit("Start with 5k complete! +120 XP")
    }

    fun emitMessage(message: String) {
        _events.tryEmit(message)
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: CourseCategory?) {
        _selectedCategory.value = category
    }

    fun selectDifficulty(difficulty: CourseDifficulty?) {
        _selectedDifficulty.value = difficulty
    }

    fun clearFilters() {
        _searchQuery.value = ""
        _selectedCategory.value = null
        _selectedDifficulty.value = null
    }

    fun toggleBookmark(courseId: String) {
        var nowBookmarked = false
        _enrollments.update { current ->
            val existing = current[courseId]
            nowBookmarked = !(existing?.bookmarked ?: false)
            val updated = (existing ?: CourseEnrollment(
                id = courseId,
                courseId = courseId,
            )).copy(bookmarked = nowBookmarked)
            current + (courseId to updated)
        }
        _events.tryEmit(
            if (nowBookmarked) "Saved to your library"
            else "Removed from saved courses"
        )
    }

    fun startOrOpenLesson(courseId: String, lessonId: String) {
        _enrollments.update { current ->
            val existing = current[courseId]
            val updated = (existing ?: CourseEnrollment(
                id = courseId,
                courseId = courseId,
            )).copy(
                enrolled = true,
                lastLessonId = lessonId,
            )
            current + (courseId to updated)
        }
    }

    fun markLessonComplete(course: Course, lesson: Lesson) {
        var newlyCompleted = false
        _enrollments.update { current ->
            val existing = current[course.id] ?: CourseEnrollment(
                id = course.id,
                courseId = course.id,
            )
            newlyCompleted = lesson.id !in existing.completedLessonIds
            val updatedIds = (existing.completedLessonIds + lesson.id).distinct()
            val progress = ((updatedIds.size * 100L) / course.lessonCount.coerceAtLeast(1)).coerceIn(0L, 100L)
            current + (course.id to existing.copy(
                enrolled = true,
                completedLessonIds = updatedIds,
                progressPercent = progress,
                lastLessonId = lesson.id,
            ))
        }
        if (newlyCompleted) {
            awardXpAndBumpStreak(lesson.xpReward.toLong())
            _events.tryEmit("Lesson complete! +${lesson.xpReward} XP")
        } else {
            _events.tryEmit("Lesson already completed")
        }
    }

    fun saveNote(course: Course, lesson: Lesson, content: String) {
        val trimmed = content.trim().take(4000)
        if (trimmed.isEmpty()) {
            _events.tryEmit("Write a thought before saving your note.")
            return
        }
        _isSavingNote.value = true
        val noteId = "${course.id}__${lesson.id}"
        val updatedNote = LessonNote(
            id = noteId,
            courseId = course.id,
            lessonId = lesson.id,
            courseTitle = course.title,
            lessonTitle = lesson.title,
            content = trimmed,
        )
        _notes.update { current ->
            listOf(updatedNote) + current.filterNot { it.id == noteId }
        }
        _isSavingNote.value = false
        _events.tryEmit("Note saved")
    }

    fun deleteNote(noteId: String) {
        _notes.update { current -> current.filterNot { it.id == noteId } }
        _events.tryEmit("Note deleted")
    }

    fun saveQuizResult(
        course: Course,
        score: Int,
        totalQuestions: Int,
        onSaved: (Long) -> Unit,
    ) {
        _isSavingQuiz.value = true
        val safeTotal = totalQuestions.coerceIn(1, 100)
        val safeScore = score.coerceIn(0, safeTotal)
        val xpEarned = safeScore * 20L + if (safeScore == safeTotal) 25L else 10L
        val result = QuizResult(
            id = UUID.randomUUID().toString(),
            courseId = course.id,
            courseTitle = course.title,
            score = safeScore.toLong(),
            totalQuestions = safeTotal.toLong(),
            xpEarned = xpEarned,
        )
        _quizResults.update { current -> listOf(result) + current }
        awardXpAndBumpStreak(xpEarned)
        _isSavingQuiz.value = false
        _events.tryEmit("Quiz score saved! +$xpEarned XP")
        onSaved(xpEarned)
    }

    fun updateDailyGoal(minutes: Long) {
        val clamped = minutes.coerceIn(5L, 180L)
        _profile.update { it.copy(dailyGoalMinutes = clamped) }
        _events.tryEmit("Daily goal updated to $clamped min")
    }

    fun updateThemeMode(preference: ThemePreference) {
        _profile.update { it.copy(themeMode = preference.value) }
    }

    fun updateDisplayName(name: String, onDone: () -> Unit = {}) {
        val clean = name.trim().take(60)
        if (clean.isEmpty()) {
            _events.tryEmit("Name cannot be empty")
            return
        }
        _profile.update { it.copy(displayName = clean) }
        _events.tryEmit("Display name updated")
        onDone()
    }

    fun resetProgress() {
        _profile.value = SampleLearningData.initialProfile
        _enrollments.value = SampleLearningData.initialEnrollments
        _notes.value = SampleLearningData.initialNotes
        _quizResults.value = SampleLearningData.initialQuizResults
        _moneyUnlocked.value = false
        _lastPaymentProvider.value = null
        _lastPaymentRef.value = null
        _events.tryEmit("Sample progress restored")
    }

    fun nextLessonFor(course: Course, enrollment: CourseEnrollment?): Lesson {
        val completed = enrollment?.completedLessonIds.orEmpty().toSet()
        val firstIncomplete = course.allLessons.firstOrNull { it.id !in completed }
        val lastOpened = enrollment?.lastLessonId?.takeIf { it.isNotBlank() }
            ?.let { CourseCatalog.findLesson(course.id, it) }
        return firstIncomplete ?: lastOpened ?: course.allLessons.first()
    }

    private fun awardXpAndBumpStreak(xpDelta: Long) {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        _profile.update { current ->
            val nextStreak = if (current.lastStudyDate == today) {
                current.streakDays.coerceAtLeast(1L)
            } else {
                (current.streakDays + 1L).coerceAtLeast(1L)
            }
            current.copy(
                totalXp = (current.totalXp + xpDelta).coerceAtLeast(0L),
                streakDays = nextStreak,
                lastStudyDate = today,
            )
        }
    }
}
