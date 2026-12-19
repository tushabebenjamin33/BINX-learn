package com.example.data

import com.example.R

val TradingCourses: List<Course> = listOf(
    Course(
        id = "trading_fundamentals",
        title = "Trading Basics & Risk Control",
        subtitle = "Candlesticks, market structure, and protecting your capital",
        category = CourseCategory.TRADING,
        difficulty = CourseDifficulty.BEGINNER,
        durationLabel = "42 min",
        instructor = "Daniel Kato",
        coverRes = R.drawable.img_course_money,
        overview = "Free, no-ads introduction to financial market trading. Learn how to read candlesticks cleanly, identify trends, calculate position size, and protect every account with disciplined stop-loss rules.",
        outcomes = listOf(
            "Read open, high, low, and close on any candlestick chart",
            "Identify uptrends, downtrends, and ranging markets",
            "Risk only 1–2% per trade with simple position sizing",
            "Place logical stop-loss and take-profit targets before entering"
        ),
        modules = listOf(
            CourseModule(
                id = "trd_m1",
                title = "Module 1 · Reading Markets",
                lessons = listOf(
                    Lesson(
                        id = "trd_l1",
                        title = "How Candlesticks Tell a Story",
                        durationMinutes = 10,
                        summary = "Understand momentum, buyers, and sellers inside every single candle.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Four prices inside one bar",
                                body = "Every candlestick displays the Open, High, Low, and Close for a chosen time frame. Long bodies show conviction; long wicks show price rejection where buyers or sellers stepped in firmly.",
                                callout = "Always read candles in context of surrounding support and resistance—never in isolation."
                            )
                        ),
                        takeaways = listOf(
                            "Body shows distance between open and close.",
                            "Wicks reveal rejected price levels.",
                            "Higher timeframes filter out short-term noise."
                        )
                    ),
                    Lesson(
                        id = "trd_l2",
                        title = "Trend vs. Range Structure",
                        durationMinutes = 11,
                        summary = "Stop fighting market direction by mapping highs and lows.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Higher highs and higher lows",
                                body = "An uptrend prints higher highs and higher lows. A downtrend prints lower highs and lower lows. When price bounces between flat boundaries, you are inside a range."
                            )
                        ),
                        takeaways = listOf(
                            "Trade with clear structure instead of guessing reversals.",
                            "Wait for confirmed breaks before switching bias.",
                            "Patience between setups prevents costly overtrading."
                        )
                    )
                )
            ),
            CourseModule(
                id = "trd_m2",
                title = "Module 2 · Capital Protection",
                lessons = listOf(
                    Lesson(
                        id = "trd_l3",
                        title = "The 1% Risk Rule",
                        durationMinutes = 11,
                        summary = "Survive losing streaks so winning streaks actually compound.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Defense comes before offense",
                                body = "Risking no more than 1–2% of total trading capital on any single idea ensures ten straight losses still leave over 80% of your account intact.",
                                codeSnippet = """Simple Position Size Check
• Account size: Sh. 1,000,000
• Max risk (1%): Sh. 10,000
• Stop distance: 5% below entry
• Position size = Risk ÷ Stop % = Sh. 200,000"""
                            )
                        ),
                        takeaways = listOf(
                            "Decide maximum loss before clicking buy or sell.",
                            "Small consistent risk keeps emotions calm.",
                            "Never double down blindly on a losing position."
                        )
                    ),
                    Lesson(
                        id = "trd_l4",
                        title = "Risk-to-Reward Ratios",
                        durationMinutes = 10,
                        summary = "Stay profitable even when you are right less than half the time.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Why 1:2 beats guessing 90% win rates",
                                body = "When winners pay twice what losers cost, winning just 40% of trades produces positive net results over time."
                            )
                        ),
                        takeaways = listOf(
                            "Target at least 2R reward for every 1R risked.",
                            "Track every trade outcome in a calm journal.",
                            "Consistency across 20 trades matters more than one trade."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "trd_q1",
                prompt = "What does a long lower wick on a candlestick usually indicate?",
                options = listOf("Zero trading activity", "Buyers stepped in and rejected lower prices", "Market closed permanently", "Guaranteed crash"),
                correctIndex = 1,
                explanation = "A long lower wick shows price pushed down during the period before buyers pushed it back up."
            ),
            QuizQuestion(
                id = "trd_q2",
                prompt = "How much of your account should a beginner typically risk on one trade?",
                options = listOf("50%", "25%", "1–2%", "100%"),
                correctIndex = 2,
                explanation = "Limiting risk to 1–2% preserves capital during inevitable losing streaks."
            ),
            QuizQuestion(
                id = "trd_q3",
                prompt = "What defines a classic uptrend?",
                options = listOf("Higher highs and higher lows", "Flat horizontal price forever", "Lower highs and lower lows", "Random gaps only"),
                correctIndex = 0,
                explanation = "Consecutive higher highs and higher lows show buyers consistently gaining control."
            )
        )
    ),
    Course(
        id = "price_action_psychology",
        title = "Price Action & Psychology",
        subtitle = "Master support, resistance, journaling, and emotional control",
        category = CourseCategory.TRADING,
        difficulty = CourseDifficulty.INTERMEDIATE,
        durationLabel = "38 min",
        instructor = "Grace Tumusiime",
        coverRes = R.drawable.img_hero_money,
        overview = "Most traders don't struggle with charts—they struggle with discipline. Learn clean support and resistance zones alongside practical routines to eliminate revenge trading and FOMO.",
        outcomes = listOf(
            "Draw key support and resistance zones cleanly",
            "Build a repeatable pre-trade checklist",
            "Recognize and interrupt FOMO and revenge trading",
            "Review weekly logs to refine your best setups"
        ),
        modules = listOf(
            CourseModule(
                id = "pa_m1",
                title = "Module 1 · Key Zones",
                lessons = listOf(
                    Lesson(
                        id = "pa_l1",
                        title = "Support & Resistance Zones",
                        durationMinutes = 10,
                        summary = "Mark areas where price repeatedly pauses or reverses.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Zones, not razor-thin lines",
                                body = "Markets react around price zones rather than exact pennies. Focus on obvious levels visible on higher charts with at least two prior touches."
                            )
                        ),
                        takeaways = listOf(
                            "Draw clean zones around multiple historical reactions.",
                            "Broken resistance often retests as future support.",
                            "Fewer stronger levels beat cluttered charts."
                        )
                    ),
                    Lesson(
                        id = "pa_l2",
                        title = "Avoiding Fakeouts",
                        durationMinutes = 9,
                        summary = "Let candle closes confirm breakouts before committing capital.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Wait for confirmation",
                                body = "Intraday spikes often trap impatient traders above key highs before snapping back inside the range. Waiting for a full close and retest dramatically filters weak setups."
                            )
                        ),
                        takeaways = listOf(
                            "Wicks breaking levels often reverse quickly.",
                            "Full closes offer stronger confirmation.",
                            "Passing on messy setups preserves energy and cash."
                        )
                    )
                )
            ),
            CourseModule(
                id = "pa_m2",
                title = "Module 2 · Trader Discipline",
                lessons = listOf(
                    Lesson(
                        id = "pa_l3",
                        title = "Stopping Revenge Trading",
                        durationMinutes = 10,
                        summary = "Set strict daily stop limits to protect clear judgment.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "The two-loss walk-away rule",
                                body = "After two consecutive losses in one day, step away from the screen for 24 hours. Markets will still be open tomorrow—protecting your mindset protects your capital.",
                                callout = "No trade is always better than an emotional trade."
                            )
                        ),
                        takeaways = listOf(
                            "Cap daily losses with a firm shutdown rule.",
                            "Separate self-worth from short-term market noise.",
                            "Review trades calmly after the session ends."
                        )
                    ),
                    Lesson(
                        id = "pa_l4",
                        title = "Keeping a Trading Journal",
                        durationMinutes = 9,
                        summary = "Turn every trade into structured feedback.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Record the why, not just the result",
                                body = "Note entry reason, stop-loss, emotion before entering, and whether you followed your plan. Over 30 logged trades, your strongest edge becomes unmistakable."
                            )
                        ),
                        takeaways = listOf(
                            "Grade yourself on following rules, not luck.",
                            "Screenshot setups before and after execution.",
                            "Double down on your highest-clarity pattern."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "pa_q1",
                prompt = "Why should support and resistance be drawn as zones rather than exact single lines?",
                options = listOf("Price reacts loosely across areas, not one penny", "Zones hide all losses", "Exact lines are illegal", "Zones eliminate risk"),
                correctIndex = 0,
                explanation = "Orders cluster across narrow price bands, creating zones rather than single exact numbers."
            ),
            QuizQuestion(
                id = "pa_q2",
                prompt = "What is the healthiest response right after two emotional losses in one day?",
                options = listOf("Double trade size immediately", "Step away and stop trading for the day", "Remove stop losses", "Open 10 random charts"),
                correctIndex = 1,
                explanation = "Walking away breaks the revenge-trading cycle and keeps your capital intact."
            ),
            QuizQuestion(
                id = "pa_q3",
                prompt = "What should a good trading journal focus on most?",
                options = listOf("Only bragging about wins", "Rule adherence, setup quality, and mindset", "Copying random signals", "Deleting losing trades"),
                correctIndex = 1,
                explanation = "Tracking process and emotion helps you repeat high-quality decisions over time."
            )
        )
    )
)
