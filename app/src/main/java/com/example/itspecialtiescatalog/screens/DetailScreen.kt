package com.example.itspecialtiescatalog.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.itspecialtiescatalog.data.Specialty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    specialty: Specialty,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text("Детали специальности")
                },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("Назад")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = specialty.title,
                style = MaterialTheme.typography.headlineSmall
            )

            Divider()

            Text(
                text = "Код специальности:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(specialty.code)

            Text(
                text = "Описание:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(specialty.description)

            Text(
                text = "Срок обучения:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(specialty.duration)

            Text(
                text = "Квалификация:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(specialty.qualification)

            Button(
                onClick = {
                    val intent = Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:+73430000000")
                    )
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Позвонить в приёмную комиссию")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    DetailScreen(
        specialty = Specialty(
            1,
            "Информационные системы и программирование",
            "Разработка программного обеспечения",
            "09.02.07",
            "3 года 10 месяцев",
            "Программист"
        ),
        onBackClick = {}
    )
}