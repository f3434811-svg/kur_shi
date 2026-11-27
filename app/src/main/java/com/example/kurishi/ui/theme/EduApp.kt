package com.example.kurishi

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch

// Ilovadagi barcha ekranlar
sealed class Screen {
    data object Home : Screen()
    data object Courses : Screen()
    data object Profile : Screen()
    data class CourseDetail(val courseId: Int) : Screen()
    data class LessonView(val courseId: Int, val lessonId: Int) : Screen()
    data class TestView(val courseId: Int) : Screen()
    data class ResultView(val courseId: Int, val answers: List<Int>) : Screen()
}

@Composable
fun EduApp(repo: Repository) {
    var user by remember { mutableStateOf(repo.currentUser()) }
    val current = user
    if (current == null) {
        Scaffold { inner ->
            Box(Modifier.padding(inner).fillMaxSize()) {
                AuthScreen(repo) { loggedIn -> user = loggedIn }
            }
        }
    } else {
        MainFlow(repo, current, onLogout = { user = null })
    }
}

@Composable
private fun MainFlow(repo: Repository, user: User, onLogout: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val stack = remember { mutableStateListOf<Screen>(Screen.Home) }
    var refresh by remember { mutableIntStateOf(0) }

    val opened = remember(refresh) { repo.openedLessonIds(user.id) }
    val results = remember(refresh) { repo.results(user.id) }
    val lastLessonId = remember(refresh) { repo.lastOpenedLessonId(user.id) }

    fun push(s: Screen) { stack.add(s) }
    fun pop() { if (stack.size > 1) stack.removeAt(stack.lastIndex) }
    fun replaceTop(s: Screen) { stack.removeAt(stack.lastIndex); stack.add(s) }
    fun switchTab(s: Screen) { stack.clear(); stack.add(s) }

    fun openLesson(courseId: Int, lessonId: Int, replace: Boolean) {
        val isNew = lessonId !in opened
        try {
            repo.markLesson(user.id, lessonId)
            refresh += 1
        } catch (e: Exception) {
            Toast.makeText(context, "Maumotni saqlab bolmadi.", android.widget.Toast.LENGTH_SHORT).show()
        }
        // Yangi dars ochilsa Telegram guruhga e'lon yuboradi
        if (isNew) {
            scope.launch {
                val lesson = SeedData.lesson(lessonId)
                val course = SeedData.courses.find { it.id == courseId }
                if (lesson != null && course != null) {
                    TelegramService.announceLesson(lesson, course)
                }
            }
        }
        val s = Screen.LessonView(courseId, lessonId)
        if (replace) replaceTop(s) else push(s)
    }

    BackHandler(enabled = stack.size > 1) { pop() }

    val screen = stack.last()
    val showBar = screen is Screen.Home || screen is Screen.Courses || screen is Screen.Profile

    Scaffold(
        bottomBar = {
            if (showBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = screen is Screen.Home,
                        onClick = { switchTab(Screen.Home) },
                        icon = { Text("🏠") },
                        label = { Text("Bosh sahifa") }
                    )
                    NavigationBarItem(
                        selected = screen is Screen.Courses,
                        onClick = { switchTab(Screen.Courses) },
                        icon = { Text("📚") },
                        label = { Text("Kurslar") }
                    )
                    NavigationBarItem(
                        selected = screen is Screen.Profile,
                        onClick = { switchTab(Screen.Profile) },
                        icon = { Text("👤") },
                        label = { Text("Profil") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { TelegramService.openGroup(context) },
                        icon = { Text("✈️") },
                        label = { Text("Guruh") }
                    )
                }
            }
        }
    ) { inner ->
        Box(Modifier.padding(inner).fillMaxSize()) {
            when (screen) {
                is Screen.Home -> HomeScreen(user, opened, results, lastLessonId) { id ->
                    push(Screen.CourseDetail(id))
                }

                is Screen.Courses -> CoursesScreen(opened) { id ->
                    push(Screen.CourseDetail(id))
                }

                is Screen.Profile -> ProfileScreen(user, opened, results) {
                    repo.logout()
                    onLogout()
                }

                is Screen.CourseDetail -> {
                    val course = SeedData.course(screen.courseId)
                    CourseDetailScreen(
                        course = course,
                        opened = opened,
                        onBack = { pop() },
                        onLesson = { lessonId -> openLesson(course.id, lessonId, false) },
                        onTest = { push(Screen.TestView(course.id)) }
                    )
                }

                is Screen.LessonView -> {
                    val course = SeedData.course(screen.courseId)
                    val lesson = course.lessons.first { it.id == screen.lessonId }
                    val next = course.lessons.getOrNull(course.lessons.indexOf(lesson) + 1)
                    LessonScreen(
                        course = course,
                        lesson = lesson,
                        nextLesson = next,
                        onBack = { pop() },
                        onNext = { if (next != null) openLesson(course.id, next.id, true) },
                        onTest = { push(Screen.TestView(course.id)) }
                    )
                }

                is Screen.TestView -> {
                    val course = SeedData.course(screen.courseId)
                    TestScreen(course, onBack = { pop() }) { answers ->
                        try {
                            repo.saveResult(user.id, course.id, calcScore(course, answers), course.questions.size)
                            refresh += 1
                        } catch (e: Exception) {
                            Toast.makeText(context, "Natijani saqlab bolmadi.", android.widget.Toast.LENGTH_SHORT).show()
                        }
                        // Test natijasini Telegram guruhga yuboradi
                        scope.launch {
                            TelegramService.announceResult(
                                user.name, course,
                                calcScore(course, answers), course.questions.size
                            )
                        }
                        replaceTop(Screen.ResultView(course.id, answers))
                    }
                }

                is Screen.ResultView -> {
                    val course = SeedData.course(screen.courseId)
                    ResultScreen(
                        course = course,
                        answers = screen.answers,
                        onRetry = { replaceTop(Screen.TestView(course.id)) },
                        onBack = { pop() }
                    )
                }
            }
        }
    }
}