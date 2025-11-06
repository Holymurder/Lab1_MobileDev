package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MyApplicationApp()
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    PROFILE("Профіль", Icons.Default.Person),
    SETTINGS("Налаштування", Icons.Default.Settings)
}


class MainViewModel : ViewModel() {
    var currentDestination by mutableStateOf(AppDestinations.PROFILE)
    var profileText by mutableStateOf("Вітаю, користувачу!")
    var settingsText by mutableStateOf("Поточний режим: звичайний")

    fun changeProfileText() {
        profileText = if (profileText.contains("Вітаю")) "Дані профілю оновлено!" else "Вітаю, користувачу!"
    }

    fun changeSettingsText() {
        settingsText = if (settingsText.contains("звичайний")) "Поточний режим: нічний" else "Поточний режим: звичайний"
    }
}


@Composable
fun MyApplicationApp(viewModel: MainViewModel = viewModel()) {
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = { Icon(it.icon, contentDescription = it.label) },
                    label = { Text(it.label) },
                    selected = it == viewModel.currentDestination,
                    onClick = { viewModel.currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            when (viewModel.currentDestination) {
                AppDestinations.PROFILE -> ProfileScreen(
                    text = viewModel.profileText,
                    onButtonClick = { viewModel.changeProfileText() },
                    modifier = Modifier.padding(innerPadding)
                )
                AppDestinations.SETTINGS -> SettingsScreen(
                    text = viewModel.settingsText,
                    onButtonClick = { viewModel.changeSettingsText() },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}


@Composable
fun ProfileScreen(text: String, onButtonClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = text, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = onButtonClick) {
            Text("Оновити профіль")
        }
    }
}


@Composable
fun SettingsScreen(text: String, onButtonClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(40.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onButtonClick) {
            Text("Змінити режим")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    MyApplicationTheme {
        MyApplicationApp()
    }
}
