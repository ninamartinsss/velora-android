package com.velora.app

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class TaskStore(context: Context) {
    private val prefs = context.getSharedPreferences("velora", Context.MODE_PRIVATE)
    fun load(): List<Task> {
        val array = JSONArray(prefs.getString("tasks", "[]") ?: "[]")
        return List(array.length()) { i -> array.getJSONObject(i).let { Task(it.getString("id"), it.getString("title"), it.getBoolean("done")) } }
    }
    fun save(tasks: List<Task>) {
        val array = JSONArray()
        tasks.forEach { array.put(JSONObject().put("id", it.id).put("title", it.title).put("done", it.done)) }
        prefs.edit().putString("tasks", array.toString()).apply()
    }
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = TaskStore(this)
        setContent { MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF781638))) { Velora(store) } }
    }
}
@Composable
fun Velora(store: TaskStore) {
    var tasks by remember { mutableStateOf(store.load()) }
    var draft by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf(Filter.ALL) }
    fun update(next: List<Task>) { store.save(next); tasks = next }
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().safeDrawingPadding().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("VELORA", style = MaterialTheme.typography.headlineLarge)
            Text("Make room for what matters.")
            Text("${tasks.count { it.done }} of ${tasks.size} completed")
            LinearProgressIndicator(progress = { Tasks.progress(tasks) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = draft, onValueChange = { if (it.length <= 120) draft = it }, label = { Text("New task") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Button(onClick = { update(Tasks.add(tasks, UUID.randomUUID().toString(), draft)); draft = "" }, enabled = draft.isNotBlank(), modifier = Modifier.fillMaxWidth()) { Text("Add task") }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Filter.entries.forEach { option -> FilterChip(selected = filter == option, onClick = { filter = option }, label = { Text(option.name.lowercase().replaceFirstChar { it.uppercase() }) }) }
            }
            val visible = Tasks.visible(tasks, filter)
            if (visible.isEmpty()) Text("No tasks here yet.")
            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(visible, key = { it.id }) { task ->
                    Card { Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = task.done, onCheckedChange = { update(Tasks.toggle(tasks, task.id)) })
                        Text(task.title, Modifier.weight(1f))
                        TextButton(onClick = { update(Tasks.remove(tasks, task.id)) }) { Text("Delete") }
                    } }
                }
            }
        }
    }
}
