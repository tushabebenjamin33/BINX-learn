package com.example.data

object SampleLearningData {
    private val nowSeconds: Long get() = System.currentTimeMillis() / 1000L

    val initialProfile: UserProfile
        get() = UserProfile(
            id = "local_learner",
            userId = "local_learner",
            displayName = "Alex Rivera",
            dailyGoalMinutes = 20L,
            totalXp = 345L,
            streakDays = 5L,
            lastStudyDate = "2026-12-18",
            themeMode = ThemePreference.DARK.value,
            createdAt = SimpleTimestamp(nowSeconds - 86400L * 7),
            updatedAt = SimpleTimestamp(nowSeconds),
        )

    val initialEnrollments: Map<String, CourseEnrollment>
        get() = mapOf(
            "start_with_5k" to CourseEnrollment(
                id = "start_with_5k",
                courseId = "start_with_5k",
                enrolled = true,
                bookmarked = true,
                completedLessonIds = listOf("s5k_l1", "s5k_l2"),
                progressPercent = 50L,
                lastLessonId = "s5k_l3",
                createdAt = SimpleTimestamp(nowSeconds - 86400L * 5),
                updatedAt = SimpleTimestamp(nowSeconds - 1800L),
            ),
            "learning_how_to_learn" to CourseEnrollment(
                id = "learning_how_to_learn",
                courseId = "learning_how_to_learn",
                enrolled = true,
                bookmarked = false,
                completedLessonIds = listOf("edu_l1"),
                progressPercent = 25L,
                lastLessonId = "edu_l2",
                createdAt = SimpleTimestamp(nowSeconds - 86400L * 3),
                updatedAt = SimpleTimestamp(nowSeconds - 7200L),
            ),
            "investing_compounding" to CourseEnrollment(
                id = "investing_compounding",
                courseId = "investing_compounding",
                enrolled = false,
                bookmarked = true,
                completedLessonIds = emptyList(),
                progressPercent = 0L,
                lastLessonId = "",
                createdAt = SimpleTimestamp(nowSeconds - 86400L * 2),
                updatedAt = SimpleTimestamp(nowSeconds - 86400L),
            ),
        )

    val initialNotes: List<LessonNote>
        get() = listOf(
            LessonNote(
                id = "start_with_5k__s5k_l1",
                courseId = "start_with_5k",
                lessonId = "s5k_l1",
                courseTitle = "Start with 5K",
                lessonTitle = "Splitting Your First $5,000",
                content = "Keep $2,500 liquid as a safety cushion, clear high-APR debt first, and put the rest to work steadily.",
                createdAt = SimpleTimestamp(nowSeconds - 3600L),
                updatedAt = SimpleTimestamp(nowSeconds - 3600L),
            ),
            LessonNote(
                id = "learning_how_to_learn__edu_l1",
                courseId = "learning_how_to_learn",
                lessonId = "edu_l1",
                courseTitle = "Learning How to Learn",
                lessonTitle = "Active Recall Beats Re-Reading",
                content = "Close the notes and explain the core idea aloud in 60 seconds—retrieval builds real memory.",
                createdAt = SimpleTimestamp(nowSeconds - 7200L),
                updatedAt = SimpleTimestamp(nowSeconds - 7200L),
            ),
        )

    val initialQuizResults: List<QuizResult>
        get() = listOf(
            QuizResult(
                id = "seed_quiz_1",
                courseId = "start_with_5k",
                courseTitle = "Start with 5K",
                score = 3L,
                totalQuestions = 3L,
                xpEarned = 85L,
                createdAt = SimpleTimestamp(nowSeconds - 5400L),
            ),
            QuizResult(
                id = "seed_quiz_2",
                courseId = "personal_finance_clarity",
                courseTitle = "Smart Budgeting & Debt",
                score = 2L,
                totalQuestions = 3L,
                xpEarned = 50L,
                createdAt = SimpleTimestamp(nowSeconds - 86400L),
            ),
        )
}
