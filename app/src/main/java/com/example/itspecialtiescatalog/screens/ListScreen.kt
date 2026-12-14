package com.example.itspecialtiescatalog.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.itspecialtiescatalog.data.Specialty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen( specialties: List<Specialty>, isDarkTheme: Boolean,
    onThemeChange: () -> Unit, onSpecialtyClick: (Int) -> Unit)
{
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text("Каталог IT-специальностей")
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                Button(
                    onClick = onThemeChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        if (isDarkTheme) {
                            "Светлая тема"
                        } else {
                            "Темная тема"
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(12.dp)
        ) {
            items(specialties) { specialty ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            onSpecialtyClick(specialty.id)
                        }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = specialty.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Код: ${specialty.code}")
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(specialty.description)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListScreenPreview() {
    ListScreen(
        specialties = listOf(
            Specialty(
                1,
                "Информационные системы и программирование",
                "Разработка программного обеспечения",
                "09.02.07",
                "3 года 10 месяцев",
                "Программист"
            )
        ),
        isDarkTheme = false,
        onThemeChange = {},
        onSpecialtyClick = {}
    )
}
