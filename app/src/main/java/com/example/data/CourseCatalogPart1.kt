package com.example.data

import com.example.R

val CoreCoursesPartOne: List<Course> = listOf(
    Course(
        id = "start_with_5k",
        title = "Start with 5K",
        subtitle = "Turn your first $5,000 into security, skill, and long-term growth",
        category = CourseCategory.MONEY,
        difficulty = CourseDifficulty.BEGINNER,
        durationLabel = "40 min",
        instructor = "Marcus Cole",
        coverRes = R.drawable.img_hero_money,
        overview = "Starting with $5,000 is one of the highest-leverage moments in personal finance. Learn a calm, step-by-step blueprint to protect downside risk, knock out expensive debt, invest cleanly, and fund high-return skills—without hype or ads.",
        outcomes = listOf(
            "Allocate your first $5,000 across safety, growth, and skill",
            "Eliminate high-interest drains before chasing risky returns",
            "Build an automated monthly habit that grows past 5K",
            "Spot costly fees and short-term hype traps early"
        ),
        modules = listOf(
            CourseModule(
                id = "s5k_m1",
                title = "Module 1 · The 5K Blueprint",
                lessons = listOf(
                    Lesson(
                        id = "s5k_l1",
                        title = "Splitting Your First $5,000",
                        durationMinutes = 10,
                        summary = "Give every dollar a clear job so your money stays calm under pressure.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "A balanced 50 / 30 / 20 starter split",
                                body = "Instead of guessing or tossing everything into one bet, divide your $5,000 into three intentional tiers: safety cash first, long-term compounding second, and high-leverage education or tools third.",
                                callout = "Rule of thumb: Protect your floor before you try to raise your ceiling.",
                                codeSnippet = """$5,000 Starter Plan
• $2,500 (50%) -> High-yield safety buffer
• $1,500 (30%) -> Broad low-cost index fund
• $1,000 (20%) -> Career / skill investment"""
                            ),
                            LessonSection(
                                heading = "Why order of operations matters",
                                body = "If a surprise repair hits when all $5,000 is locked in a volatile market, you may be forced to sell at a loss or swipe a high-APR card. Keeping half liquid buys peace of mind."
                            )
                        ),
                        takeaways = listOf(
                            "Split $5,000 across safety, growth, and personal leverage.",
                            "Liquid cash keeps surprise bills from derailing investments.",
                            "Adjust the split based on existing debt and income stability."
                        )
                    ),
                    Lesson(
                        id = "s5k_l2",
                        title = "Clearing High-APR Debt First",
                        durationMinutes = 10,
                        summary = "Understand why paying off 22% interest beats chasing average returns.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Guaranteed return via payoff",
                                body = "Every dollar you put toward a 20%+ credit card balance delivers a guaranteed, risk-free return equal to that interest rate. Few investments reliably beat high-APR debt after taxes.",
                                codeSnippet = """Example: $1,500 Balance at 22% APR
• Annual interest cost: ~$330/year
• Paying it off = +22% guaranteed return
• Frees monthly cash flow immediately"""
                            ),
                            LessonSection(
                                heading = "Keep a mini cushion while paying down",
                                body = "Hold at least $1,000 in accessible savings so you never have to re-borrow while attacking high-rate balances."
                            )
                        ),
                        takeaways = listOf(
                            "High-APR balances quietly compound against you every month.",
                            "Paying down debt is a risk-free, tax-free effective return.",
                            "Pair debt payoff with a starter $1,000 buffer."
                        )
                    )
                )
            ),
            CourseModule(
                id = "s5k_m2",
                title = "Module 2 · Putting 5K to Work",
                lessons = listOf(
                    Lesson(
                        id = "s5k_l3",
                        title = "Automating Past Your First 5K",
                        durationMinutes = 10,
                        summary = "Turn a starting lump sum into a repeatable wealth system.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Pay yourself automatically",
                                body = "Your initial $5,000 is the spark; monthly consistency is the fuel. Schedule automatic transfers right after payday so saving and investing happen before discretionary spending.",
                                callout = "Even $200/month added to a calm plan creates dramatic momentum over 5–10 years."
                            ),
                            LessonSection(
                                heading = "Avoid lifestyle creep",
                                body = "Whenever your income rises, send half of the raise straight into savings or investments before expanding fixed monthly bills."
                            )
                        ),
                        takeaways = listOf(
                            "Automate payday transfers so consistency needs zero willpower.",
                            "Treat raises as an accelerator for your net worth.",
                            "Review progress quarterly instead of checking daily."
                        )
                    ),
                    Lesson(
                        id = "s5k_l4",
                        title = "Investing in High-ROI Skills",
                        durationMinutes = 10,
                        summary = "Use a small slice of capital to boost your future earning power.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Your earning power is an asset",
                                body = "Early in your journey, increasing your annual income by $5,000–$10,000 through practical certifications, tools, or books can dwarf the return on a small cash account."
                            ),
                            LessonSection(
                                heading = "Filter out shiny distractions",
                                body = "Before spending on any course or tool, write down the exact skill or outcome it unlocks and the free resources you already have."
                            )
                        ),
                        takeaways = listOf(
                            "Targeted skill upgrades can compound your lifetime income.",
                            "Prioritize fundamentals before paying for pricey upgrades.",
                            "Measure every expense by lasting value, not hype."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "s5k_q1",
                prompt = "Why should part of your first $5,000 stay in accessible savings?",
                options = listOf("To earn 100% yearly interest", "So surprise bills don't force high-APR debt or selling investments", "To pay hidden account fees", "Savings accounts never lose purchasing power"),
                correctIndex = 1,
                explanation = "A liquid safety buffer protects your long-term investments from unexpected short-term expenses."
            ),
            QuizQuestion(
                id = "s5k_q2",
                prompt = "Paying off a 22% APR credit card balance is similar to earning what?",
                options = listOf("0% return", "A guaranteed ~22% return on that cash", "A speculative jackpot", "A variable tax penalty"),
                correctIndex = 1,
                explanation = "Every dollar paid toward high-interest debt permanently avoids that yearly interest charge."
            ),
            QuizQuestion(
                id = "s5k_q3",
                prompt = "What turns a starting $5,000 into lasting long-term momentum?",
                options = listOf("Daily emotional trading", "Consistent automated contributions over time", "Ignoring fees completely", "Waiting for perfect headlines"),
                correctIndex = 1,
                explanation = "Automating regular deposits builds steady compounding without relying on guesswork."
            )
        )
    ),
    Course(
        id = "personal_finance_clarity",
        title = "Smart Budgeting & Debt",
        subtitle = "Build calm cash flow, emergency buffers, and clear habits",
        category = CourseCategory.MONEY,
        difficulty = CourseDifficulty.BEGINNER,
        durationLabel = "35 min",
        instructor = "David Okafor",
        coverRes = R.drawable.img_course_money,
        overview = "Financial confidence comes from simple systems, not complicated spreadsheets. Learn how to organize monthly cash flow, build a resilient emergency cushion, and compare borrowing costs clearly.",
        outcomes = listOf(
            "Organize monthly income with a flexible spending plan",
            "Size an emergency fund around essential expenses",
            "Compare APR and total repayment before borrowing",
            "Cut silent recurring leaks without feeling deprived"
        ),
        modules = listOf(
            CourseModule(
                id = "fin_m1",
                title = "Module 1 · Money Systems",
                lessons = listOf(
                    Lesson(
                        id = "fin_l1",
                        title = "The 50/30/20 Cash Flow Plan",
                        durationMinutes = 9,
                        summary = "Give every dollar a calm purpose without tracking every coffee.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Three clear buckets",
                                body = "Direct roughly 50% of take-home pay to essentials (housing, food, transport), 30% to wants and joy, and 20% to savings or debt payoff. Adapt the ratios to fit your real life.",
                                callout = "Automating savings on payday removes willpower from the equation."
                            )
                        ),
                        takeaways = listOf(
                            "Separate fixed essentials from flexible spending.",
                            "Automate savings transfers before discretionary spending.",
                            "Adjust percentages honestly as income or bills shift."
                        )
                    ),
                    Lesson(
                        id = "fin_l2",
                        title = "Building an Emergency Cushion",
                        durationMinutes = 9,
                        summary = "Turn surprise expenses into minor inconveniences.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Start small, build steadily",
                                body = "Aim first for one month of essential expenses, then grow toward 3–6 months in a separate, accessible savings account away from daily checking."
                            )
                        ),
                        takeaways = listOf(
                            "Base your target on essential bills, not gross income.",
                            "Keep emergency cash liquid and separate from spending.",
                            "Even small weekly deposits build steady protection."
                        )
                    )
                )
            ),
            CourseModule(
                id = "fin_m2",
                title = "Module 2 · Smart Borrowing",
                lessons = listOf(
                    Lesson(
                        id = "fin_l3",
                        title = "Understanding APR & Total Cost",
                        durationMinutes = 9,
                        summary = "See the real price of borrowing before signing up.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "Look past the monthly payment",
                                body = "Longer loan terms lower monthly bills while inflating total interest paid. APR captures yearly borrowing costs including many required fees."
                            )
                        ),
                        takeaways = listOf(
                            "Compare loans using APR and total repayment amount.",
                            "Prioritize the highest-APR balance first to cut interest.",
                            "Check for prepayment penalties before accelerating payoff."
                        )
                    ),
                    Lesson(
                        id = "fin_l4",
                        title = "Auditing Silent Money Leaks",
                        durationMinutes = 8,
                        summary = "Reclaim hundreds a year from forgotten subscriptions and fees.",
                        xpReward = 35,
                        sections = listOf(
                            LessonSection(
                                heading = "The 20-minute monthly reset",
                                body = "Scan your last 30 days of statements once a month. Cancel unused renewals, renegotiate recurring bills, and redirect the difference directly into savings."
                            )
                        ),
                        takeaways = listOf(
                            "Recurring small fees add up fast across a full year.",
                            "One monthly check-in beats daily budget stress.",
                            "Redirect canceled bills straight into your savings goal."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "fin_q1",
                prompt = "In the 50/30/20 framework, what does the 20% bucket represent?",
                options = listOf("Rent and utilities", "Savings and debt payoff", "Dining out", "Travel upgrades"),
                correctIndex = 1,
                explanation = "The 20% bucket builds future resilience through saving, investing, or paying down debt."
            ),
            QuizQuestion(
                id = "fin_q2",
                prompt = "Where is the best place to hold a starter emergency fund?",
                options = listOf("High-volatility speculative bet", "Accessible low-risk savings account", "Locked 10-year bond", "Unsecured cash envelope"),
                correctIndex = 1,
                explanation = "Emergency cash should stay safe and reachable when unexpected bills arise."
            ),
            QuizQuestion(
                id = "fin_q3",
                prompt = "Which number best reveals the yearly cost of a loan including fees?",
                options = listOf("Down payment", "APR", "Credit limit", "Monthly minimum"),
                correctIndex = 1,
                explanation = "APR expresses annual borrowing costs including most mandatory fees."
            )
        )
    ),
    Course(
        id = "investing_compounding",
        title = "Investing & Compounding",
        subtitle = "Index funds, low fees, diversification, and patient growth",
        category = CourseCategory.MONEY,
        difficulty = CourseDifficulty.INTERMEDIATE,
        durationLabel = "42 min",
        instructor = "Nadia Haddad",
        coverRes = R.drawable.img_course_money,
        overview = "Build grounded investing intuition free of noisy hype. Understand compound growth, diversification across thousands of companies, why expense ratios matter, and how to stay calm during market dips.",
        outcomes = listOf(
            "Explain how compounding multiplies long-term contributions",
            "Compare diversified index funds with single-company bets",
            "Spot how tiny annual fees erode decades of growth",
            "Stay disciplined through normal market volatility"
        ),
        modules = listOf(
            CourseModule(
                id = "inv_m1",
                title = "Module 1 · Growth Fundamentals",
                lessons = listOf(
                    Lesson(
                        id = "inv_l1",
                        title = "How Compounding Actually Works",
                        durationMinutes = 11,
                        summary = "Why time invested often beats trying to predict headlines.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Returns earning returns",
                                body = "When dividends and gains stay invested, future growth builds on both your original contribution and previous gains. Over decades, the curve bends sharply upward.",
                                codeSnippet = """Rule of 72 (Quick Estimate)
Years to double ≈ 72 ÷ annual % return
• At 6%: ~12 years
• At 8%: ~9 years
• At 10%: ~7.2 years"""
                            )
                        ),
                        takeaways = listOf(
                            "Starting early gives compounding vastly more runway.",
                            "Use the Rule of 72 for quick mental doubling estimates.",
                            "Stay invested steadily rather than jumping in and out."
                        )
                    ),
                    Lesson(
                        id = "inv_l2",
                        title = "Diversification & Index Funds",
                        durationMinutes = 11,
                        summary = "Own a slice of the whole market instead of guessing one winner.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Spreading single-company risk",
                                body = "Broad low-cost index funds hold hundreds or thousands of companies across industries. If one business stumbles, others keep powering the portfolio forward.",
                                callout = "Diversification replaces guessing winners with owning steady progress."
                            )
                        ),
                        takeaways = listOf(
                            "Broad index funds reduce single-company risk.",
                            "Check the expense ratio—lower fees keep more growth in your pocket.",
                            "Simplicity often outperforms complex trading strategies."
                        )
                    )
                )
            ),
            CourseModule(
                id = "inv_m2",
                title = "Module 2 · Staying Disciplined",
                lessons = listOf(
                    Lesson(
                        id = "inv_l3",
                        title = "The Hidden Cost of Fees",
                        durationMinutes = 10,
                        summary = "See why 1% extra in annual fees adds up to tens of thousands.",
                        xpReward = 40,
                        sections = listOf(
                            LessonSection(
                                heading = "Small percentages compound both ways",
                                body = "Just like returns compound in your favor, ongoing annual management fees compound against you every year—even when markets dip."
                            )
                        ),
                        takeaways = listOf(
                            "Always inspect fund expense ratios before buying.",
                            "Fees subtract from growth every single year automatically.",
                            "Compare low-cost index options against active fees."
                        )
                    ),
                    Lesson(
                        id = "inv_l4",
                        title = "Handling Market Dips Calmly",
                        durationMinutes = 10,
                        summary = "Prepare your mindset before volatility arrives.",
                        xpReward = 45,
                        sections = listOf(
                            LessonSection(
                                heading = "Volatility is the price of long-term returns",
                                body = "Short-term drops are a normal feature of equity markets, not a bug. Written rules—like automating steady monthly purchases—help prevent panic selling."
                            )
                        ),
                        takeaways = listOf(
                            "Expect temporary declines as normal market rhythm.",
                            "Avoid selling long-term assets purely out of short-term fear.",
                            "Keep near-term money (under 3–5 years) out of volatile assets."
                        )
                    )
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                id = "inv_q1",
                prompt = "Using the Rule of 72, roughly how long does money take to double at 8% per year?",
                options = listOf("4 years", "9 years", "18 years", "24 years"),
                correctIndex = 1,
                explanation = "72 divided by 8 equals approximately 9 years to double."
            ),
            QuizQuestion(
                id = "inv_q2",
                prompt = "What is the main advantage of a broad low-cost index fund?",
                options = listOf("It guarantees zero dips", "Instant diversification with minimal fees", "It predicts tomorrow's news", "It replaces emergency cash"),
                correctIndex = 1,
                explanation = "Broad index funds spread risk across many companies while keeping annual costs very low."
            ),
            QuizQuestion(
                id = "inv_q3",
                prompt = "Which money should generally stay out of volatile stock markets?",
                options = listOf("Retirement 25 years away", "Cash needed within the next 1–2 years", "Long-term 15-year goals", "Surplus compounding fund"),
                correctIndex = 1,
                explanation = "Near-term needs belong in safe, liquid savings so a market dip never disrupts your plans."
            )
        )
    )
)
