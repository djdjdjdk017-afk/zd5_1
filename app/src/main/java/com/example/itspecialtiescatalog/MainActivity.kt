package com.example.itspecialtiescatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.itspecialtiescatalog.navigation.AppNavGraph
import com.example.itspecialtiescatalog.ui.theme.ITSpecialtiesCatalogTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var isDarkTheme by rememberSaveable {
                mutableStateOf(false)
            }

            ITSpecialtiesCatalogTheme(
                darkTheme = isDarkTheme
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    AppNavGraph(
                        isDarkTheme = isDarkTheme,
                        onThemeChange = {
                            isDarkTheme = !isDarkTheme
                        }
                    )
                }
            }
        }
    }
}
