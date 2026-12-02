package com.mangavoice.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MangaVoiceApp()
        }
    }
}

@Composable
fun MangaVoiceApp() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "MangaVoice AI",
                    style = MaterialTheme.typography.headlineLarge
                )

                Spacer(modifier = Modifier.height(25.dp))

                Text("دستیار هوشمند خواندن و ترجمه")

                Spacer(modifier = Modifier.height(30.dp))

                listOf(
                    "📷 عکس‌خوان و ترجمه",
                    "📖 مانهواخوان",
                    "🔊 خواندن متن با صدا",
                    "📱 خواندن متن صفحه",
                    "⬇️ اسکرول خودکار",
                    "⚙️ تنظیمات"
                ).forEach { item ->
                    Button(
                        onClick = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Text(item)
                    }
                }
            }
        }
    }
}
