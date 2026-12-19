package com.example.data

import androidx.annotation.DrawableRes

enum class CourseCategory(val label: String) {
    MONEY("Money"),
    TRADING("Trading"),
    EDUCATION("Education"),
}

enum class CourseDifficulty(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
}

enum class ThemePreference(val value: String, val label: String) {
    SYSTEM("system", "System"),
    LIGHT("light", "Light"),
    DARK("dark", "Dark");

    companion object {
        fun fromRaw(raw: String?): ThemePreference =
            entries.firstOrNull { it.value == raw } ?: SYSTEM
    }
}

data class LessonSection(
    val heading: String,
    val body: String,
    val callout: String? = null,
    val codeSnippet: String? = null,
)

data class Lesson(
    val id: String,
    val title: String,
    val durationMinutes: Int,
    val summary: String,
    val xpReward: Int,
    val sections: List<LessonSection>,
    val takeaways: List<String>,
)

data class CourseModule(
    val id: String,
    val title: String,
    val lessons: List<Lesson>,
)

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
)

data class Course(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: CourseCategory,
    val difficulty: CourseDifficulty,
    val durationLabel: String,
    val instructor: String,
    @DrawableRes val coverRes: Int,
    val overview: String,
    val outcomes: List<String>,
    val modules: List<CourseModule>,
    val quiz: List<QuizQuestion>,
) {
    val allLessons: List<Lesson> get() = modules.flatMap { it.lessons }
    val lessonCount: Int get() = allLessons.size
    val totalXp: Int get() = allLessons.sumOf { it.xpReward } + quiz.size * 20
    val isPaid: Boolean get() = category == CourseCategory.MONEY
}

data class SimpleTimestamp(val seconds: Long = 0L)

data class UserProfile(
    val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val dailyGoalMinutes: Long = 15L,
    val totalXp: Long = 0L,
    val streakDays: Long = 0L,
    val lastStudyDate: String = "",
    val themeMode: String = ThemePreference.SYSTEM.value,
    val createdAt: SimpleTimestamp = SimpleTimestamp(),
    val updatedAt: SimpleTimestamp = SimpleTimestamp(),
)

data class CourseEnrollment(
    val id: String = "",
    val courseId: String = "",
    val enrolled: Boolean = false,
    val bookmarked: Boolean = false,
    val completedLessonIds: List<String> = emptyList(),
    val progressPercent: Long = 0L,
    val lastLessonId: String = "",
    val createdAt: SimpleTimestamp = SimpleTimestamp(),
    val updatedAt: SimpleTimestamp = SimpleTimestamp(),
)

data class LessonNote(
    val id: String = "",
    val courseId: String = "",
    val lessonId: String = "",
    val courseTitle: String = "",
    val lessonTitle: String = "",
    val content: String = "",
    val createdAt: SimpleTimestamp = SimpleTimestamp(),
    val updatedAt: SimpleTimestamp = SimpleTimestamp(),
)

data class QuizResult(
    val id: String = "",
    val courseId: String = "",
    val courseTitle: String = "",
    val score: Long = 0L,
    val totalQuestions: Long = 1L,
    val xpEarned: Long = 0L,
    val createdAt: SimpleTimestamp = SimpleTimestamp(),
)
