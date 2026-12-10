package com.krugdev.newscatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

data class FeedItem(val id: Int, val title: String, val subtitle: String)

class AppViewModel : ViewModel() {
    private val seed = listOf(
        FeedItem(1, "Главная новость", "Краткий лид абзаца"),
        FeedItem(2, "Обновление каталога", "Новые позиции в наличии"),
        FeedItem(3, "Акция недели", "Скидки до 20%"),
    )
    var items by mutableStateOf(seed)
        private set

    fun toggleDone(id: Int) {
        items = items.map { if (it.id == id) it.copy(subtitle = it.subtitle + " ✓") else it }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val vm: AppViewModel = viewModel()
                var tab by remember { mutableIntStateOf(0) }
                Scaffold(
                    topBar = { TopAppBar(title = { Text("Лента и каталог") }) },
                    bottomBar = {
                        NavigationBar {
                            listOf("Лента", "Каталог", "Профиль").forEachIndexed { index, label ->
                                NavigationBarItem(
                                    selected = tab == index,
                                    onClick = { tab = index },
                                    label = { Text(label) },
                                    icon = { Text("•") }
                                )
                            }
                        }
                    }
                ) { padding ->
                    when (tab) {
                        0 -> FeedList(vm, Modifier.padding(padding))
                        1 -> Catalog(Modifier.padding(padding))
                        else -> Profile(Modifier.padding(padding))
                    }
                }
            }
        }
    }
}

@Composable
private fun FeedList(vm: AppViewModel, modifier: Modifier = Modifier) {
    LazyColumn(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(vm.items) { item ->
            ElevatedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleMedium)
                    Text(item.subtitle, style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = { vm.toggleDone(item.id) }) { Text("Отметить") }
                }
            }
        }
    }
}

@Composable
private fun Catalog(modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Каталог", style = MaterialTheme.typography.headlineSmall)
        Text("Фильтры и карточки товаров — слой UI отделён от ViewModel.")
    }
}

@Composable
private fun Profile(modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp)) {
        Text("Профиль", style = MaterialTheme.typography.headlineSmall)
        Text("Демо-экран входа и настроек для портфолио.")
    }
}
