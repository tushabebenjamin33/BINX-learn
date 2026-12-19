package com.example.data

import com.example.R

val CoreCoursesPartTwo: List<Course> = listOf(
    Course(
        id = "learning_how_to_learn",
        title = "Learning How to Learn",
        subtitle = "Master active recall, spaced repetition, and deep focus",
        category = CourseCategory.EDUCATION,
        difficulty = CourseDifficulty.BEGINNER,
        durationLabel = "36 min",
        instructor = "Dr. Hannah Brooks",
        coverRes = R.drawable.img_course_education,
        overview = "Education works best when you work with how memory actually forms. Replace passive highlighting with proven science-backed techniques that help you remember more in less study time.",
        outcomes = listOf(
            "Use active recall instead of passive re-reading",
            "Schedule spaced review intervals for lasting retention",
            "Explain tricky concepts clearly with the Feynman method",
            "Protect distraction-free focus blocks each day"
        ),
        modules = listOf(
            CourseModule(
                id = "edu_m1",
                title = "Module 1 · Memory & Recall",
                lessons = listOf(
                    Lesson(
                        id = "edu_l1",
                        title = "Active Recall Beats Re-Reading",
                        durationMinutes = 9,
                        summary = "Pulling ideas out of memory strengthens them far more than rereading.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Test yourself early and often",
                                body = "Highlighting feels productive because familiar words glide past smoothly—that is the illusion of competence. Closing the book and summarizing from memory forces real neural pathways to fire.",
                                callout = "Five minutes of self-quizzing beats thirty minutes of passive highlighting."
                            )
                        ),
                        takeaways = listOf(
                            "Close your notes and recall core ideas aloud or on paper.",
                            "Struggling briefly to remember actually deepens retention.",
                            "Turn chapter headings into self-test questions."
                        )
                    ),
                    Lesson(
                        id = "edu_l2",
                        title = "Spaced Repetition Timing",
                        durationMinutes = 9,
                        summary = "Review just before you forget to lock knowledge in long term.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Beat the forgetting curve",
                                body = "Cramming fits facts into short-term memory only to lose them days later. Expanding intervals—reviewing after 1 day, 3 days, 1 week, and 1 month—makes recall effortless.",
                                codeSnippet = """Simple Spacing Rhythm
• Day 1: Learn + quick self-quiz
• Day 3: 5-minute recall check
• Day 7: Apply to a real example
• Day 30: Refresh key takeaways"""
                            )
                        ),
                        takeaways = listOf(
                            "Short spaced sessions outperform marathon cram nights.",
                            "Increase the gap each time you recall an item cleanly.",
                            "Consistency compounds just like saving money."
                        )
                    )
                )
            ),
            CourseModule(
                id = "edu_m2",
                title = "Module 2 · Deep Understanding",
                lessons = listOf(
                    Lesson(
                        id = "edu_l3",
                        title = "The Feynman Explanation Method",
                        durationMinutes = 9,
                        summary = "Spot hidden gaps by explaining a topic in plain everyday words.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Simplicity exposes real mastery",
                                body = "Write down an idea as if teaching a curious 12-year-old. Wherever you hide behind jargon or hesitate, you just found the exact piece worth revisiting."
                            )
                        ),
                        takeaways = listOf(
                            "Replace jargon with simple, concrete language.",
                            "Stumbles highlight exactly what to review next.",
                            "Teaching others cements your own understanding."
                        )
                    ),
                    Lesson(
                        id = "edu_l4",
                        title = "Focused 25-Minute Study Blocks",
                        durationMinutes = 9,
                        summary = "Protect your attention from notifications and task-switching.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Single-task for real depth",
                                body = "Every notification glance steals minutes of recovery focus. Set a 25-minute timer, silence distractions, finish one clear goal, then take a real 5-minute reset away from screens."
                            )
                        ),
                        takeaways = listOf(
                            "Define one specific goal before starting the timer.",
                            "Mute notifications during focused study sprints.",
                            "Take brief physical breaks between deep blocks."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "edu_q1",
                prompt = "Which study habit strengthens long-term memory the most?",
                options = listOf("Re-reading highlighted sentences", "Active recall without peeking at notes", "Copying paragraphs word for word", "Leaving all review until exam night"),
                correctIndex = 1,
                explanation = "Retrieving ideas directly from memory builds stronger retention than passive re-reading."
            ),
            QuizQuestion(
                id = "edu_q2",
                prompt = "What is the purpose of spaced repetition?",
                options = listOf("Studying 8 hours straight once", "Reviewing at expanding intervals before you forget", "Skipping practice questions", "Memorizing random jargon"),
                correctIndex = 1,
                explanation = "Timed spacing reinforces memory right as recall begins to fade."
            ),
            QuizQuestion(
                id = "edu_q3",
                prompt = "In the Feynman Method, what signals a gap in your understanding?",
                options = listOf("Finishing quickly", "Needing complex jargon instead of plain words", "Taking a short break", "Using examples"),
                correctIndex = 1,
                explanation = "If you cannot explain a concept simply, you have found a piece to clarify further."
            )
        )
    ),
    Course(
        id = "critical_thinking_logic",
        title = "Critical Thinking & Decisions",
        subtitle = "Spot biases, weigh evidence, and reason from first principles",
        category = CourseCategory.EDUCATION,
        difficulty = CourseDifficulty.INTERMEDIATE,
        durationLabel = "40 min",
        instructor = "Prof. Samuel Grant",
        coverRes = R.drawable.img_course_education,
        overview = "Strong education isn't only about memorizing facts—it's knowing how to judge claims, test assumptions, and make calm decisions when information is messy or noisy.",
        outcomes = listOf(
            "Recognize confirmation bias and herd thinking",
            "Break complex problems down to first principles",
            "Separate correlation clues from proven causes",
            "Write clearer two-way vs. one-way door decisions"
        ),
        modules = listOf(
            CourseModule(
                id = "ct_m1",
                title = "Module 1 · Clear Thinking",
                lessons = listOf(
                    Lesson(
                        id = "ct_l1",
                        title = "First-Principles Reasoning",
                        durationMinutes = 10,
                        summary = "Rebuild tough problems from fundamental truths instead of copying habits.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Question inherited defaults",
                                body = "Instead of asking 'How does everyone else do this?', break the problem into what is definitely true, then build up a fresh, simpler solution from there.",
                                callout = "Separate facts you verified from assumptions you inherited."
                            )
                        ),
                        takeaways = listOf(
                            "List assumptions explicitly before choosing a path.",
                            "Strip away habit and noise to inspect the core constraints.",
                            "Test small prototypes before making big commitments."
                        )
                    ),
                    Lesson(
                        id = "ct_l2",
                        title = "Spotting Cognitive Biases",
                        durationMinutes = 10,
                        summary = "Catch confirmation bias and sunk-cost traps in daily life.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Ask what would change your mind",
                                body = "Our brains naturally hunt for evidence that confirms what we already believe. Actively reading the strongest counter-argument sharpens your judgment immediately."
                            )
                        ),
                        takeaways = listOf(
                            "Look intentionally for evidence that disagrees with you.",
                            "Ignore sunk costs when deciding your best next step.",
                            "Slow down big decisions when emotions run high."
                        )
                    )
                )
            ),
            CourseModule(
                id = "ct_m2",
                title = "Module 2 · Better Choices",
                lessons = listOf(
                    Lesson(
                        id = "ct_l3",
                        title = "One-Way vs. Two-Way Doors",
                        durationMinutes = 10,
                        summary = "Match research speed to whether a choice is reversible.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Move fast on reversible decisions",
                                body = "Reversible two-way doors let you act, learn, and adjust quickly. Save deep analysis and second opinions for irreversible one-way door choices."
                            )
                        ),
                        takeaways = listOf(
                            "Act quickly on low-cost, easily reversible tests.",
                            "Slow down and gather facts on permanent commitments.",
                            "Avoid treating small everyday choices like lifelong vows."
                        )
                    ),
                    Lesson(
                        id = "ct_l4",
                        title = "Correlation vs. Causation",
                        durationMinutes = 10,
                        summary = "Avoid jumping from interesting patterns to weak conclusions.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Watch for hidden third factors",
                                body = "Two trends rising together rarely prove one drives the other. Check for timing, sample size, and lurking variables before betting time or money on a headline."
                            )
                        ),
                        takeaways = listOf(
                            "Co-movement is a clue worth checking, not proof of cause.",
                            "Ask what hidden driver might influence both outcomes.",
                            "Demand real evidence over loud confidence."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "ct_q1",
                prompt = "What best counters confirmation bias?",
                options = listOf("Reading only sources that agree with you", "Actively seeking strong counter-evidence", "Deciding faster under pressure", "Ignoring base rates"),
                correctIndex = 1,
                explanation = "Testing your view against strong opposing evidence uncovers blind spots quickly."
            ),
            QuizQuestion(
                id = "ct_q2",
                prompt = "How should you handle a reversible 'two-way door' decision?",
                options = listOf("Delay it for months", "Test and decide reasonably quickly", "Treat it as irreversible", "Never revisit it"),
                correctIndex = 1,
                explanation = "Reversible choices reward quick experimentation and course correction."
            ),
            QuizQuestion(
                id = "ct_q3",
                prompt = "If two metrics rise together every summer, what should you check first?",
                options = listOf("Assume the first causes the second", "Look for a shared third factor", "Ignore both metrics", "Double your bet immediately"),
                correctIndex = 1,
                explanation = "Hidden variables frequently drive correlated trends without direct causation."
            )
        )
    ),
    Course(
        id = "earth_climate_science",
        title = "Earth & Climate Systems",
        subtitle = "Understand energy balance, oceans, and renewable solutions",
        category = CourseCategory.EDUCATION,
        difficulty = CourseDifficulty.BEGINNER,
        durationLabel = "38 min",
        instructor = "Dr. Samira Patel",
        coverRes = R.drawable.img_course_science,
        overview = "Explore how sunlight, oceans, forests, and atmosphere interact to regulate Earth's climate. Build clear scientific intuition about the carbon cycle and practical clean-energy transitions.",
        outcomes = listOf(
            "Explain how the natural greenhouse effect keeps Earth livable",
            "Track carbon movement between air, land, and oceans",
            "Compare solar, wind, and battery storage strengths",
            "Distinguish weather snapshots from long-term climate trends"
        ),
        modules = listOf(
            CourseModule(
                id = "sci_m1",
                title = "Module 1 · How Climate Works",
                lessons = listOf(
                    Lesson(
                        id = "sci_l1",
                        title = "Earth's Energy Balance",
                        durationMinutes = 10,
                        summary = "See how incoming sunlight and outgoing heat shape global temperatures.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Incoming light, outgoing heat",
                                body = "Earth absorbs visible sunlight during the day and radiates infrared energy back toward space. Atmospheric gases temporarily hold part of that heat, keeping the planet livable.",
                                callout = "Weather is what you dress for today; climate is the pattern you stock your closet for."
                            )
                        ),
                        takeaways = listOf(
                            "Climate depends on absorbed vs. radiated energy.",
                            "The natural greenhouse effect keeps liquid water possible.",
                            "Bright snow and ice reflect more sunlight than dark surfaces."
                        )
                    ),
                    Lesson(
                        id = "sci_l2",
                        title = "The Carbon Cycle & Oceans",
                        durationMinutes = 10,
                        summary = "Trace how carbon circulates between living forests and deep seas.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Nature's carbon sponges",
                                body = "Forests, grasslands, and ocean plankton continuously pull carbon dioxide from the air and store it in biomass and water."
                            )
                        ),
                        takeaways = listOf(
                            "Oceans absorb a huge share of excess heat and CO2.",
                            "Healthy soils and forests store carbon over decades.",
                            "Protecting ecosystems preserves natural climate buffers."
                        )
                    )
                )
            ),
            CourseModule(
                id = "sci_m2",
                title = "Module 2 · Clean Energy",
                lessons = listOf(
                    Lesson(
                        id = "sci_l3",
                        title = "Solar, Wind & Grid Storage",
                        durationMinutes = 9,
                        summary = "Discover why blending clean sources delivers reliable power.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Complementary generation",
                                body = "Solar peaks during bright afternoons while wind often blows stronger at night and in winter. Pairing renewables with batteries smooths supply cleanly."
                            )
                        ),
                        takeaways = listOf(
                            "Solar and wind complement each other across day and night.",
                            "Batteries shift clean energy into evening demand peaks.",
                            "Efficiency upgrades lower demand before building new supply."
                        )
                    ),
                    Lesson(
                        id = "sci_l4",
                        title = "Climate Action Frameworks",
                        durationMinutes = 9,
                        summary = "Evaluate practical mitigation and adaptation steps.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Mitigation vs. adaptation",
                                body = "Mitigation cuts emissions through clean energy and efficiency. Adaptation prepares communities with shade trees, flood defenses, and resilient infrastructure."
                            )
                        ),
                        takeaways = listOf(
                            "Mitigation reduces root-cause emissions.",
                            "Adaptation lowers risks from changing weather patterns.",
                            "Both strategies work together for lasting resilience."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "sci_q1",
                prompt = "Which term describes bright ice reflecting incoming sunlight back to space?",
                options = listOf("Convection", "Albedo effect", "Osmosis", "Refraction"),
                correctIndex = 1,
                explanation = "Albedo measures how strongly a surface reflects sunlight; snow and ice have high albedo."
            ),
            QuizQuestion(
                id = "sci_q2",
                prompt = "Planting urban shade trees to handle hotter summers is an example of:",
                options = listOf("Adaptation", "Combustion", "Fossil storage", "Sublimation"),
                correctIndex = 0,
                explanation = "Adaptation adjusts infrastructure and spaces to stay safe as temperatures shift."
            ),
            QuizQuestion(
                id = "sci_q3",
                prompt = "Why pair wind power with solar power and batteries?",
                options = listOf("They only work in rain", "They complement each other across times and weather", "They double transmission loss", "Batteries generate sunlight"),
                correctIndex = 1,
                explanation = "Combining solar, wind, and storage balances generation across daylight and nighttime demand."
            )
        )
    )
)

object CourseCatalog {
    val allCourses: List<Course> = CoreCoursesPartOne + TradingCourses + CoreCoursesPartTwo

    fun findById(courseId: String): Course? = allCourses.firstOrNull { it.id == courseId }

    fun findLesson(courseId: String, lessonId: String): Lesson? =
        findById(courseId)?.allLessons?.firstOrNull { it.id == lessonId }

    fun search(
        query: String,
        category: CourseCategory?,
        difficulty: CourseDifficulty?,
    ): List<Course> {
        val trimmed = query.trim().lowercase()
        return allCourses.filter { course ->
            val matchesCategory = category == null || course.category == category
            val matchesDifficulty = difficulty == null || course.difficulty == difficulty
            val matchesQuery = trimmed.isEmpty() ||
                course.title.lowercase().contains(trimmed) ||
                course.subtitle.lowercase().contains(trimmed) ||
                course.category.label.lowercase().contains(trimmed) ||
                course.instructor.lowercase().contains(trimmed)
            matchesCategory && matchesDifficulty && matchesQuery
        }
    }
}
