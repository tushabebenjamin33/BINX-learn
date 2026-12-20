package com.example
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MonetizationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.CourseCatalog
import com.example.data.MoneyMakingCatalog
import com.example.data.ThemePreference
import com.example.ui.LearningViewModel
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

private object Routes {
    const val WELCOME = "welcome"
    const val START_5K = "start_5k"
    const val PAYMENT = "payment"
    const val HOME = "home"
    const val EARN = "earn"
    const val EXPLORE = "explore"
    const val LIBRARY = "library"
    const val PROFILE = "profile"
    const val MONEY_METHOD = "money_method/{methodId}"
    const val COURSE = "course/{courseId}"
    const val LESSON = "lesson/{courseId}/{lessonId}"
    const val QUIZ = "quiz/{courseId}"

    fun moneyMethod(methodId: String) = "money_method/$methodId"
    fun course(courseId: String) = "course/$courseId"
    fun lesson(courseId: String, lessonId: String) = "lesson/$courseId/$lessonId"
    fun quiz(courseId: String) = "quiz/$courseId"
}

private data class TopTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

private val TOP_TABS = listOf(
    TopTab(Routes.HOME, "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    TopTab(Routes.EARN, "Earn", Icons.Rounded.MonetizationOn, Icons.Outlined.MonetizationOn),
    TopTab(Routes.EXPLORE, "Explore", Icons.Rounded.Explore, Icons.Outlined.Explore),
    TopTab(
        Routes.LIBRARY,
        "Library",
        Icons.AutoMirrored.Rounded.MenuBook,
        Icons.AutoMirrored.Outlined.MenuBook
    ),
    TopTab(Routes.PROFILE, "Profile", Icons.Rounded.Person, Icons.Outlined.Person),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
        )
        setContent {
            BinxAppShell()
        }
    }
}

@Composable
fun BinxAppShell(
    viewModel: LearningViewModel = viewModel(),
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = rememberNavController()

    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val enrollments by viewModel.enrollments.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val quizResults by viewModel.quizResults.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedDifficulty by viewModel.selectedDifficulty.collectAsStateWithLifecycle()
    val isSavingNote by viewModel.isSavingNote.collectAsStateWithLifecycle()
    val isSavingQuiz by viewModel.isSavingQuiz.collectAsStateWithLifecycle()
    val userEmail by viewModel.userEmail.collectAsStateWithLifecycle()
    val lesson5kIndex by viewModel.lesson5kIndex.collectAsStateWithLifecycle()
    val moneyUnlocked by viewModel.moneyUnlocked.collectAsStateWithLifecycle()
    val lastPaymentProvider by viewModel.lastPaymentProvider.collectAsStateWithLifecycle()
    val lastPaymentRef by viewModel.lastPaymentRef.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    val themePref = ThemePreference.fromRaw(profile.themeMode)
    val darkTheme = when (themePref) {
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showTopChrome = currentRoute in setOf(
        Routes.HOME,
        Routes.EARN,
        Routes.EXPLORE,
        Routes.LIBRARY,
        Routes.PROFILE,
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? ComponentActivity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    BinxLearnTheme(darkTheme = darkTheme) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isWideScreen = maxWidth >= 600.dp 
            Image(
painter = painterResource(id = R.drawable.binx_bg),
contentDescription = null,
modifier = Modifier.fillMaxSize(),
contentScale = ContentScale.Crop
)

            val navigateTopTab: (String) -> Unit = { route ->
                navController.navigate(route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }

            Scaffold(
                containerColor = Color.Transparent,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (showTopChrome && !isWideScreen) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            tonalElevation = 2.dp,
                        ) {
                            TOP_TABS.forEach { tab ->
                                val selected = backStackEntry?.destination?.hierarchy?.any {
                                    it.route == tab.route
                                } == true
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label,
                                        )
                                    },
                                    label = { Text(tab.label, maxLines = 1) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    ),
                                    modifier = Modifier.testTag("nav_tab_${tab.route}"),
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            bottom = if (showTopChrome && !isWideScreen) innerPadding.calculateBottomPadding() else 0.dp
                        )
                ) {
                    if (showTopChrome && isWideScreen) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
                        ) {
                            TOP_TABS.forEach { tab ->
                                val selected = backStackEntry?.destination?.hierarchy?.any {
                                    it.route == tab.route
                                } == true
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label,
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag("rail_tab_${tab.route}"),
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                            .padding(
                                top = if (showTopChrome) innerPadding.calculateTopPadding() else 0.dp
                            )
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = Routes.WELCOME,
                        ) {
                            composable(Routes.WELCOME) {
                                WelcomeBackScreen(
                                    onSignInSuccess = { email, name ->
                                        viewModel.signInLocal(email, name)
                                        viewModel.setLesson5kIndex(0)
                                        navController.navigate(Routes.START_5K) {
                                            popUpTo(Routes.WELCOME) { inclusive = true }
                                        }
                                    },
                                    onSocialSignIn = { provider ->
                                        viewModel.signInLocal("alex.rivera@binx.app", "Alex Rivera")
                                        viewModel.setLesson5kIndex(0)
                                        viewModel.emitMessage("Continuing in preview mode ($provider)")
                                        navController.navigate(Routes.START_5K) {
                                            popUpTo(Routes.WELCOME) { inclusive = true }
                                        }
                                    },
                                    onForgotPasswordMessage = { msg ->
                                        viewModel.emitMessage(msg)
                                    },
                                )
                            }

                            composable(Routes.PAYMENT) {
                                PaymentScreen(
                                    alreadyUnlocked = moneyUnlocked,
                                    existingProvider = lastPaymentProvider,
                                    existingRef = lastPaymentRef,
                                    onBack = { navController.popBackStack() },
                                    onConfirmUnlock = viewModel::unlockMoneyLessons,
                                    onContinueToMoneyLessons = {
                                        viewModel.setLesson5kIndex(0)
                                        navController.navigate(Routes.START_5K) {
                                            popUpTo(Routes.PAYMENT) { inclusive = true }
                                        }
                                    },
                                )
                            }

                            composable(Routes.START_5K) {
                                Start5kLessonScreen(
                                    lessonIndex = lesson5kIndex,
                                    onLessonIndexChange = viewModel::setLesson5kIndex,
                                    onClose = {
                                        navController.navigate(Routes.HOME) {
                                            popUpTo(Routes.START_5K) { inclusive = true }
                                        }
                                    },
                                    onSaveForLater = {
                                        viewModel.save5kForLater()
                                        navController.navigate(Routes.HOME) {
                                            popUpTo(Routes.START_5K) { inclusive = true }
                                        }
                                    },
                                    onCompleteFlow = {
                                        viewModel.complete5kFlow()
                                        navController.navigate(Routes.HOME) {
                                            popUpTo(Routes.START_5K) { inclusive = true }
                                        }
                                    },
                                    moneyUnlocked = moneyUnlocked,
                                    onUnlockMoney = { navController.navigate(Routes.PAYMENT) },
                                )
                            }

                            composable(Routes.HOME) {
                                HomeScreen(
                                    profile = profile,
                                    enrollments = enrollments,
                                    onCourseClick = { id ->
                                        val course = CourseCatalog.findById(id)
                                        when {
                                            id == "start_with_5k" -> navController.navigate(Routes.START_5K)
                                            course?.isPaid == true && !moneyUnlocked -> navController.navigate(Routes.course(id))
                                            else -> navController.navigate(Routes.course(id))
                                        }
                                    },
                                    onContinueLesson = { courseId, lessonId ->
                                        val course = CourseCatalog.findById(courseId)
                                        when {
                                            courseId == "start_with_5k" -> navController.navigate(Routes.START_5K)
                                            course?.isPaid == true && !moneyUnlocked -> navController.navigate(Routes.PAYMENT)
                                            else -> {
                                                viewModel.startOrOpenLesson(courseId, lessonId)
                                                navController.navigate(Routes.lesson(courseId, lessonId))
                                            }
                                        }
                                    },
                                    onBookmarkToggle = viewModel::toggleBookmark,
                                    onExploreClick = { navigateTopTab(Routes.EXPLORE) },
                                    isWideScreen = isWideScreen,
                                    moneyUnlocked = moneyUnlocked,
                                    onUnlockMoney = { navController.navigate(Routes.PAYMENT) },
                                    onEarnClick = { navigateTopTab(Routes.EARN) },
                                    onMoneyMethodClick = { methodId ->
                                        if (moneyUnlocked) navController.navigate(Routes.moneyMethod(methodId))
                                        else navController.navigate(Routes.PAYMENT)
                                    },
                                )
                            }

                            composable(Routes.EARN) {
                                MoneyMakingScreen(
                                    moneyUnlocked = moneyUnlocked,
                                    isWideScreen = isWideScreen,
                                    onUnlockClick = { navController.navigate(Routes.PAYMENT) },
                                    onMethodClick = { methodId ->
                                        navController.navigate(Routes.moneyMethod(methodId))
                                    },
                                )
                            }

                            composable(
                                route = Routes.MONEY_METHOD,
                                arguments = listOf(navArgument("methodId") { type = NavType.StringType }),
                            ) { entry ->
                                val methodId = entry.arguments?.getString("methodId").orEmpty()
                                val method = MoneyMakingCatalog.findById(methodId)
                                    ?: MoneyMakingCatalog.methods.first()
                                MoneyMethodDetailScreen(
                                    method = method,
                                    moneyUnlocked = moneyUnlocked,
                                    onBack = { navController.popBackStack() },
                                    onUnlockClick = { navController.navigate(Routes.PAYMENT) },
                                )
                            }

                            composable(Routes.EXPLORE) {
                                ExploreScreen(
                                    searchQuery = searchQuery,
                                    selectedCategory = selectedCategory,
                                    selectedDifficulty = selectedDifficulty,
                                    enrollments = enrollments,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onSelectCategory = viewModel::selectCategory,
                                    onSelectDifficulty = viewModel::selectDifficulty,
                                    onClearFilters = viewModel::clearFilters,
                                    onCourseClick = { id ->
                                        if (id == "start_with_5k") navController.navigate(Routes.START_5K)
                                        else navController.navigate(Routes.course(id))
                                    },
                                    onBookmarkToggle = viewModel::toggleBookmark,
                                    isWideScreen = isWideScreen,
                                    moneyUnlocked = moneyUnlocked,
                                )
                            }

                            composable(Routes.LIBRARY) {
                                LibraryScreen(
                                    enrollments = enrollments,
                                    notes = notes,
                                    onCourseClick = { id ->
                                        if (id == "start_with_5k") navController.navigate(Routes.START_5K)
                                        else navController.navigate(Routes.course(id))
                                    },
                                    onNoteClick = { courseId, lessonId ->
                                        val course = CourseCatalog.findById(courseId)
                                        if (course?.isPaid == true && !moneyUnlocked) {
                                            navController.navigate(Routes.PAYMENT)
                                        } else {
                                            navController.navigate(Routes.lesson(courseId, lessonId))
                                        }
                                    },
                                    onDeleteNote = viewModel::deleteNote,
                                    onBookmarkToggle = viewModel::toggleBookmark,
                                    onExploreClick = { navigateTopTab(Routes.EXPLORE) },
                                    moneyUnlocked = moneyUnlocked,
                                )
                            }

                            composable(Routes.PROFILE) {
                                ProfileScreen(
                                    profile = profile,
                                    userEmail = userEmail,
                                    enrollments = enrollments,
                                    quizResults = quizResults,
                                    onUpdateDailyGoal = viewModel::updateDailyGoal,
                                    onUpdateThemeMode = viewModel::updateThemeMode,
                                    onUpdateDisplayName = viewModel::updateDisplayName,
                                    onResetProgress = viewModel::resetProgress,
                                    moneyUnlocked = moneyUnlocked,
                                    paymentRef = lastPaymentRef,
                                    onUnlockMoney = { navController.navigate(Routes.PAYMENT) },
                                )
                            }

                            composable(
                                route = Routes.COURSE,
                                arguments = listOf(navArgument("courseId") { type = NavType.StringType }),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                val course = CourseCatalog.findById(courseId) ?: CourseCatalog.allCourses.first()
                                val enrollment = enrollments[course.id]
                                val nextLesson = viewModel.nextLessonFor(course, enrollment)
                                val locked = course.isPaid && !moneyUnlocked
                                CourseDetailScreen(
                                    course = course,
                                    enrollment = enrollment,
                                    nextLesson = nextLesson,
                                    onBack = { navController.popBackStack() },
                                    onBookmarkToggle = { viewModel.toggleBookmark(course.id) },
                                    onOpenLesson = { lessonId ->
                                        if (locked) {
                                            navController.navigate(Routes.PAYMENT)
                                        } else {
                                            viewModel.startOrOpenLesson(course.id, lessonId)
                                            navController.navigate(Routes.lesson(course.id, lessonId))
                                        }
                                    },
                                    onOpenQuiz = {
                                        if (locked) navController.navigate(Routes.PAYMENT)
                                        else navController.navigate(Routes.quiz(course.id))
                                    },
                                    isLocked = locked,
                                    onUnlockClick = { navController.navigate(Routes.PAYMENT) },
                                )
                            }

                            composable(
                                route = Routes.LESSON,
                                arguments = listOf(
                                    navArgument("courseId") { type = NavType.StringType },
                                    navArgument("lessonId") { type = NavType.StringType },
                                ),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                                val course = CourseCatalog.findById(courseId) ?: CourseCatalog.allCourses.first()
                                val lesson = CourseCatalog.findLesson(course.id, lessonId) ?: course.allLessons.first()
                                val enrollment = enrollments[course.id]
                                val isCompleted = lesson.id in enrollment?.completedLessonIds.orEmpty()
                                val existingNote = notes.firstOrNull {
                                    it.courseId == course.id && it.lessonId == lesson.id
                                }

                                LessonScreen(
                                    course = course,
                                    lesson = lesson,
                                    isCompleted = isCompleted,
                                    existingNote = existingNote,
                                    isSavingNote = isSavingNote,
                                    onBack = { navController.popBackStack() },
                                    onMarkComplete = { viewModel.markLessonComplete(course, lesson) },
                                    onOpenLesson = { nextId ->
                                        viewModel.startOrOpenLesson(course.id, nextId)
                                        navController.navigate(Routes.lesson(course.id, nextId)) {
                                            popUpTo(Routes.LESSON) { inclusive = true }
                                        }
                                    },
                                    onOpenQuiz = { navController.navigate(Routes.quiz(course.id)) },
                                    onSaveNote = { content -> viewModel.saveNote(course, lesson, content) },
                                    onDeleteNote = { noteId -> viewModel.deleteNote(noteId) },
                                )
                            }

                            composable(
                                route = Routes.QUIZ,
                                arguments = listOf(navArgument("courseId") { type = NavType.StringType }),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                val course = CourseCatalog.findById(courseId) ?: CourseCatalog.allCourses.first()
                                QuizScreen(
                                    course = course,
                                    isSavingQuiz = isSavingQuiz,
                                    onBack = { navController.popBackStack() },
                                    onSaveAndFinish = { score, total ->
                                        viewModel.saveQuizResult(course, score, total) {
                                            navController.popBackStack()
                                        }
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
