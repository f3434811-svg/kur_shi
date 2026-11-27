package com.example.kurishi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Profil: foydalanuvchi ma'lumotlari, o'tilgan darslar va test natijalari
@Composable
fun ProfileScreen(user: User, opened: Set<Int>, results: List<TestResult>, onLogout: () -> Unit) {
    val openedLessons = SeedData.allLessons().filter { it.id in opened }
    val dateFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text("👤", fontSize = 48.sp)
                Text(user.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(user.contact, style = MaterialTheme.typography.bodyMedium)
            }
        }
        item { Text("O'tilgan darslar (${openedLessons.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
        if (openedLessons.isEmpty()) {
            item { Text("Hali dars ochilmagan. Kurslar bo'limidan boshlang.") }
        } else {
            items(openedLessons) { lesson ->
                val course = SeedData.courseOfLesson(lesson.id)
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("✅ ${lesson.title}", fontWeight = FontWeight.Bold)
                        Text(course?.title ?: "", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        item { Text("Test natijalari (${results.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
        if (results.isEmpty()) {
            item { Text("Hali test topshirilmagan.") }
        } else {
            items(results) { r ->
                val course = SeedData.course(r.courseId)
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(course.title, fontWeight = FontWeight.Bold)
                        Text("To'g'ri javoblar: ${r.score} / ${r.total} (${r.score * 100 / r.total}%)")
                        Text(dateFormat.format(Date(r.takenAt)), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        item { OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) { Text("Chiqish") } }
    }
}