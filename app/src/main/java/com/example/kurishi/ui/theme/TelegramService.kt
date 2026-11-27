package com.example.kurishi

import android.content.Context
import android.content.Intent
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

// ==================== SOZLAMALAR ====================
// BotFather dan olgan tokenni shu yerga yozing
const val TELEGRAM_BOT_TOKEN = "YOUR_BOT_TOKEN_HERE"

// Guruh chat ID sini shu yerga yozing (manfiy bo'ladi, masalan: -1001234567890)
const val TELEGRAM_CHAT_ID = "YOUR_CHAT_ID_HERE"

// Guruh havolasi (t.me/... ko'rinishida)
const val TELEGRAM_GROUP_URL = "https://t.me/Abdullayv_D"
// =====================================================

object TelegramService {

    // Guruhga xabar yuboradi (yangi dars e'loni uchun)
    // Koroutin ichida chaqiriladi, UI threadini bloklamaydi
    suspend fun sendMessage(text: String): Boolean = withContext(Dispatchers.IO) {
        if (TELEGRAM_BOT_TOKEN == "YOUR_BOT_TOKEN_HERE" || TELEGRAM_CHAT_ID == "YOUR_CHAT_ID_HERE") {
            return@withContext false // Token kiritilmagan, yubormaslik
        }
        return@withContext try {
            val encoded = URLEncoder.encode(text, "UTF-8")
            val url = URL(
                "https://api.telegram.org/bot$TELEGRAM_BOT_TOKEN" +
                        "/sendMessage?chat_id=$TELEGRAM_CHAT_ID&text=$encoded&parse_mode=HTML"
            )
            val conn = url.openConnection() as HttpURLConnection
            conn.connectTimeout = 8000
            conn.readTimeout = 8000
            conn.requestMethod = "GET"
            val code = conn.responseCode
            conn.disconnect()
            code == 200
        } catch (e: Exception) {
            false // Internet yo'q yoki xato — ilova ishini to'xtatmasin
        }
    }

    // Yangi dars qo'shilganda guruhga e'lon yuboradi
    suspend fun announceLesson(lesson: Lesson, course: Course) {
        val text = """
            📚 <b>Yangi dars qo'shildi!</b>

            📖 Kurs: ${course.title}
            🎯 Dars: ${lesson.title}
            📝 Mavzu: ${lesson.topic}

            ${lesson.emoji} ${lesson.text.lines().take(2).joinToString(" ")}...

            👉 Darsni ochish uchun EduPlatform ilovasini ishga tushiring!
        """.trimIndent()
        sendMessage(text)
    }

    // Foydalanuvchi ro'yxatdan o'tganda xabar yuboradi
    suspend fun announceNewUser(userName: String) {
        val text = "👋 Yangi foydalanuvchi qo'shildi: <b>$userName</b> EduPlatform ga ro'yxatdan o'tdi!"
        sendMessage(text)
    }

    // Test natijasi e'lon qilinadi
    suspend fun announceResult(userName: String, course: Course, score: Int, total: Int) {
        val percent = score * 100 / total
        val emoji = when {
            percent >= 80 -> "🏆"
            percent >= 50 -> "👍"
            else -> "📖"
        }
        val text = """
            $emoji <b>${userName}</b> test topshirdi!

            📚 Kurs: ${course.title}
            ✅ Natija: $score / $total ($percent%)
        """.trimIndent()
        sendMessage(text)
    }

    // Guruh havolasini brauzerda ochadi
    fun openGroup(context: Context) {
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(TELEGRAM_GROUP_URL)))
        } catch (e: Exception) {
            // Telegram o'rnatilmagan bo'lsa brauzerda ochiladi
        }
    }
}