package com.example.kurishi

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Bosh sahifa: salomlashish, so'nggi faollik va kurslar
@Composable
fun HomeScreen(
    user: User,
    opened: Set<Int>,
    results: List<TestResult>,
    lastLessonId: Int?,
    onCourse: (Int) -> Unit
) {
    val lastLesson = lastLessonId?.let { SeedData.lesson(it) }
    val lastResult = results.firstOrNull()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text("Salom, ${user.name}! 👋", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Bugun nimani o'rganamiz?")
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("So'nggi faollik", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Ochilgan darslar: ${opened.size} / ${SeedData.allLessons().size}")
                    Text("Topshirilgan testlar: ${results.size}")
                    if (lastLesson == null && lastResult == null) {
                        Text("Hali faollik yo'q. Kursni tanlab, birinchi darsni oching.")
                    }
                    if (lastLesson != null) {
                        Text("Oxirgi dars: ${lastLesson.title}")
                    }
                    if (lastResult != null) {
                        val c = SeedData.course(lastResult.courseId)
                        Text("Oxirgi test: ${c.title} — ${lastResult.score}/${lastResult.total}")
                    }
                }
            }
        }
        item { Text("Kurslar", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
        items(SeedData.courses) { course ->
            CourseCard(course, opened) { onCourse(course.id) }
        }
    }
}

// Fanlar / kurslar ro'yxati
@Composable
fun CoursesScreen(opened: Set<Int>, onCourse: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Fanlar va kurslar", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold) }
        items(SeedData.courses) { course ->
            CourseCard(course, opened) { onCourse(course.id) }
        }
    }
}

// Kurs sahifasi: tavsif, darslar ketma-ketligi va testga o'tish tugmasi
@Composable
fun CourseDetailScreen(
    course: Course,
    opened: Set<Int>,
    onBack: () -> Unit,
    onLesson: (Int) -> Unit,
    onTest: () -> Unit
) {
    val done = course.lessons.count { it.id in opened }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { BackRow("${course.emoji} ${course.title}", onBack) }
        item {
            Column {
                Text(course.description)
                ProgressBar(done.toFloat() / course.lessons.size, Modifier.padding(top = 8.dp))
                Text("$done / ${course.lessons.size} dars o'tilgan", style = MaterialTheme.typography.labelMedium)
            }
        }
        item { Text("Darslar", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
        itemsIndexed(course.lessons) { index, lesson ->
            Card(modifier = Modifier.fillMaxWidth().clickable { onLesson(lesson.id) }) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("${index + 1}. ${lesson.title}", fontWeight = FontWeight.Bold)
                        Text("Mavzu: ${lesson.topic}", style = MaterialTheme.typography.bodySmall)
                    }
                    if (lesson.id in opened) Text("✅")
                }
            }
        }
        item {
            Button(onClick = onTest, modifier = Modifier.fillMaxWidth()) {
                Text("📝 Testni boshlash (${course.questions.size} savol)")
            }
        }
    }
}

// Dars sahifasi: mavzu, matn, rasm (emoji) va video havola
@Composable
fun LessonScreen(
    course: Course,
    lesson: Lesson,
    nextLesson: Lesson?,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onTest: () -> Unit
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BackRow(lesson.title, onBack)
        Text("${course.title} • Mavzu: ${lesson.topic}", style = MaterialTheme.typography.labelLarge)

        Box(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                    Text(lesson.emoji, fontSize = 72.sp)
                }
            }
        }

        Text(lesson.text, style = MaterialTheme.typography.bodyLarge, lineHeight = 26.sp)

        lesson.videoUrl?.let { url ->
            OutlinedButton(
                onClick = {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    } catch (e: Exception) {
                        Toast.makeText(context, "Videoni ochib bo'lmadi. Brauzer o'rnatilganini tekshiring.", Toast.LENGTH_LONG).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("▶️ Video darsni ochish") }
        }

        if (nextLesson != null) {
            Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) {
                Text("Keyingi dars: ${nextLesson.title}")
            }
        } else {
            Button(onClick = onTest, modifier = Modifier.fillMaxWidth()) {
                Text("📝 Kurs tugadi — testga o'tish")
            }
        }
    }
}