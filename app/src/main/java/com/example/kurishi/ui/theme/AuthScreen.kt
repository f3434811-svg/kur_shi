package com.example.kurishi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

// Ro'yxatdan o'tish va tizimga kirish ekrani
@Composable
fun AuthScreen(repo: Repository, onLoggedIn: (User) -> Unit) {
    var isRegister by rememberSaveable { mutableStateOf(false) }
    var name by rememberSaveable { mutableStateOf("") }
    var contact by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🎓 EduPlatform", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Fanlar, darslar va bilimni tekshirish — bir joyda", style = MaterialTheme.typography.bodyMedium)

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (isRegister) {
                OutlinedButton(onClick = { isRegister = false; message = null }, modifier = Modifier.weight(1f)) { Text("Kirish") }
                Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("Ro'yxatdan o'tish") }
            } else {
                Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("Kirish") }
                OutlinedButton(onClick = { isRegister = true; message = null }, modifier = Modifier.weight(1f)) { Text("Ro'yxatdan o'tish") }
            }
        }

        if (isRegister) {
            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("Ism") }, singleLine = true, modifier = Modifier.fillMaxWidth()
            )
        }
        OutlinedTextField(
            value = contact, onValueChange = { contact = it },
            label = { Text("Email yoki telefon raqam") }, singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text(if (isRegister) "Parol (kamida 6 belgi)" else "Parol") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )

        message?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Button(
            onClick = {
                try {
                    val user = if (isRegister) repo.register(name, contact, password)
                    else repo.login(contact, password)
                    onLoggedIn(user)
                } catch (e: IllegalArgumentException) {
                    message = e.message
                } catch (e: Exception) {
                    message = "Kutilmagan xatolik yuz berdi. Qayta urinib ko'ring."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(if (isRegister) "Hisob yaratish" else "Kirish") }
    }
}