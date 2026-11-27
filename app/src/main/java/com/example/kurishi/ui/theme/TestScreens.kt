package com.example.kurishi

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// To'g'ri javoblar sonini hisoblaydi
fun calcScore(course: Course, answers: List<Int>): Int =
    course.questions.indices.count { answers.getOrNull(it) == course.questions[it].correctIndex }

// Test ekrani: savollar ketma-ket, variantlardan biri tanlanadi
@Composable
fun TestScreen(course: Course, onBack: () -> Unit, onFinish: (List<Int>) -> Unit) {
    val questions = course.questions
    var index by remember { mutableIntStateOf(0) }
    val answers = remember { mutableStateListOf<Int>().apply { repeat(questions.size) { add(-1) } } }
    var warning by remember { mutableStateOf<String?>(null) }
    val q = questions[index]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BackRow("Test: ${course.title}", onBack)
        Text("Savol ${index + 1} / ${questions.size}", style = MaterialTheme.typography.labelLarge)
        ProgressBar((index + 1f) / questions.size)
        Text(q.text, style = MaterialTheme.typography.titleLarge)

        q.options.forEachIndexed { i, option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { answers[index] = i; warning = null }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = answers[index] == i, onClick = { answers[index] = i; warning = null })
                Text(option)
            }
        }

        warning?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (index > 0) {
                OutlinedButton(onClick = { index -= 1; warning = null }) { Text("Oldingisi") }
            }
            Button(onClick = {
                when {
                    answers[index] < 0 -> warning = "Davom etish uchun javobni tanlang"
                    index < questions.size - 1 -> { index += 1; warning = null }
                    else -> onFinish(answers.toList())
                }
            }) { Text(if (index < questions.size - 1) "Keyingisi" else "Yakunlash") }
        }
    }
}

// Natija ekrani: ball, foiz va har bir savol bo'yicha to'g'ri javob
@Composable
fun ResultScreen(course: Course, answers: List<Int>, onRetry: () -> Unit, onBack: () -> Unit) {
    val total = course.questions.size
    val score = calcScore(course, answers)
    val percent = score * 100 / total
    val comment = when {
        percent >= 80 -> "Ajoyib natija! 🎉"
        percent >= 50 -> "Yaxshi, lekin yana takrorlasangiz bo'ladi."
        else -> "Darslarni qayta ko'rib chiqib, testni yana topshiring."
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Test natijasi", style = MaterialTheme.typography.titleMedium)
                    Text("To'g'ri javoblar: $score / $total", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Ball: $percent%")
                    Text(comment)
                }
            }
        }
        itemsIndexed(course.questions) { i, q ->
            val chosen = answers.getOrNull(i) ?: -1
            val correct = chosen == q.correctIndex
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("${i + 1}. ${q.text}", fontWeight = FontWeight.Bold)
                    val chosenText = q.options.getOrNull(chosen) ?: "javob berilmagan"
                    Text((if (correct) "✅ " else "❌ ") + "Sizning javobingiz: $chosenText")
                    if (!correct) Text("To'g'ri javob: ${q.options[q.correctIndex]}")
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onRetry) { Text("Qayta topshirish") }
                OutlinedButton(onClick = onBack) { Text("Kursga qaytish") }
            }
        }
    }
}