package com.example.kurishi

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Patterns
import java.security.MessageDigest
import java.util.UUID

// Telefon xotirasidagi SQLite bazasi. Ilova yopilib qayta ochilsa ham ma'lumotlar saqlanadi.
private class EduDbHelper(context: Context) : SQLiteOpenHelper(context, "edu.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE users(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, " +
                    "contact TEXT NOT NULL UNIQUE, salt TEXT NOT NULL, hash TEXT NOT NULL)"
        )
        db.execSQL(
            "CREATE TABLE progress(user_id INTEGER NOT NULL, lesson_id INTEGER NOT NULL, " +
                    "opened_at INTEGER NOT NULL, PRIMARY KEY(user_id, lesson_id))"
        )
        db.execSQL(
            "CREATE TABLE results(id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER NOT NULL, " +
                    "course_id INTEGER NOT NULL, score INTEGER NOT NULL, total INTEGER NOT NULL, taken_at INTEGER NOT NULL)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
}

class Repository(context: Context) {
    private val helper = EduDbHelper(context)
    private val prefs = context.getSharedPreferences("edu_prefs", Context.MODE_PRIVATE)

    // ---------- Hisob ----------

    fun register(name: String, contact: String, password: String): User {
        val n = name.trim()
        val c = normalizeContact(contact)
        require(n.length >= 2) { "Ismingizni kiriting (kamida 2 harf)" }
        require(c != null) { "Email yoki telefon raqamini to'g'ri kiriting" }
        require(password.length >= 6) { "Parol kamida 6 belgidan iborat bo'lsin" }

        val salt = UUID.randomUUID().toString()
        val values = ContentValues().apply {
            put("name", n)
            put("contact", c)
            put("salt", salt)
            put("hash", hash(salt, password))
        }
        val id = try {
            helper.writableDatabase.insertOrThrow("users", null, values)
        } catch (e: SQLiteConstraintException) {
            throw IllegalArgumentException("Bu email yoki telefon bilan hisob allaqachon mavjud")
        }
        prefs.edit().putInt("user_id", id.toInt()).apply()
        return User(id.toInt(), n, c)
    }

    fun login(contact: String, password: String): User {
        val c = normalizeContact(contact)
            ?: throw IllegalArgumentException("Email yoki telefon raqamini to'g'ri kiriting")
        require(password.isNotEmpty()) { "Parolni kiriting" }

        helper.readableDatabase.rawQuery(
            "SELECT id, name, salt, hash FROM users WHERE contact = ?", arrayOf(c)
        ).use { cur ->
            if (cur.moveToFirst() && cur.getString(3) == hash(cur.getString(2), password)) {
                val user = User(cur.getInt(0), cur.getString(1), c)
                prefs.edit().putInt("user_id", user.id).apply()
                return user
            }
        }
        throw IllegalArgumentException("Email/telefon yoki parol noto'g'ri")
    }

    // Ilova qayta ochilganda oxirgi kirgan foydalanuvchini qaytaradi
    fun currentUser(): User? {
        val id = prefs.getInt("user_id", -1)
        if (id < 0) return null
        helper.readableDatabase.rawQuery(
            "SELECT name, contact FROM users WHERE id = ?", arrayOf(id.toString())
        ).use { cur ->
            if (cur.moveToFirst()) return User(id, cur.getString(0), cur.getString(1))
        }
        return null
    }

    fun logout() {
        prefs.edit().remove("user_id").apply()
    }

    // ---------- Darslar bo'yicha progress ----------

    fun markLesson(userId: Int, lessonId: Int) {
        val v = ContentValues().apply {
            put("user_id", userId)
            put("lesson_id", lessonId)
            put("opened_at", System.currentTimeMillis())
        }
        helper.writableDatabase.insertWithOnConflict("progress", null, v, SQLiteDatabase.CONFLICT_REPLACE)
    }

    fun openedLessonIds(userId: Int): Set<Int> {
        val ids = mutableSetOf<Int>()
        helper.readableDatabase.rawQuery(
            "SELECT lesson_id FROM progress WHERE user_id = ?", arrayOf(userId.toString())
        ).use { cur -> while (cur.moveToNext()) ids.add(cur.getInt(0)) }
        return ids
    }

    fun lastOpenedLessonId(userId: Int): Int? {
        helper.readableDatabase.rawQuery(
            "SELECT lesson_id FROM progress WHERE user_id = ? ORDER BY opened_at DESC LIMIT 1",
            arrayOf(userId.toString())
        ).use { cur -> if (cur.moveToFirst()) return cur.getInt(0) }
        return null
    }

    // ---------- Test natijalari ----------

    fun saveResult(userId: Int, courseId: Int, score: Int, total: Int) {
        val v = ContentValues().apply {
            put("user_id", userId)
            put("course_id", courseId)
            put("score", score)
            put("total", total)
            put("taken_at", System.currentTimeMillis())
        }
        helper.writableDatabase.insertOrThrow("results", null, v)
    }

    fun results(userId: Int): List<TestResult> {
        val list = mutableListOf<TestResult>()
        helper.readableDatabase.rawQuery(
            "SELECT course_id, score, total, taken_at FROM results WHERE user_id = ? ORDER BY id DESC",
            arrayOf(userId.toString())
        ).use { cur ->
            while (cur.moveToNext()) {
                list.add(TestResult(cur.getInt(0), cur.getInt(1), cur.getInt(2), cur.getLong(3)))
            }
        }
        return list
    }

    // ---------- Yordamchi funksiyalar ----------

    // Email bo'lsa kichik harfga o'tkazadi, telefon bo'lsa faqat raqamlarini qoldiradi. Noto'g'ri bo'lsa null.
    private fun normalizeContact(raw: String): String? {
        val s = raw.trim().lowercase()
        if (Patterns.EMAIL_ADDRESS.matcher(s).matches()) return s
        val digits = s.filter { it.isDigit() }
        val onlyPhoneChars = s.isNotEmpty() && s.all { it.isDigit() || it in "+-() " }
        return if (onlyPhoneChars && digits.length in 9..15) digits else null
    }

    // Parol bazada ochiq holda saqlanmaydi: tasodifiy "tuz" bilan SHA-256 xeshi saqlanadi
    private fun hash(salt: String, password: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest((salt + password).toByteArray())
            .joinToString("") { "%02x".format(it) }
}