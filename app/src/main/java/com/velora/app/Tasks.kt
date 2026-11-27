package com.velora.app

data class Task(val id: String, val title: String, val done: Boolean = false)
enum class Filter { ALL, ACTIVE, DONE }
object Tasks {
    fun add(items: List<Task>, id: String, title: String): List<Task> {
        val clean = title.trim()
        require(clean.isNotEmpty() && clean.length <= 120)
        require(items.none { it.id == id })
        return items + Task(id, clean)
    }
    fun toggle(items: List<Task>, id: String) = items.map { if (it.id == id) it.copy(done = !it.done) else it }
    fun remove(items: List<Task>, id: String) = items.filterNot { it.id == id }
    fun visible(items: List<Task>, filter: Filter) = items.filter { when(filter) { Filter.ALL -> true; Filter.ACTIVE -> !it.done; Filter.DONE -> it.done } }
    fun progress(items: List<Task>): Float = if (items.isEmpty()) 0f else items.count { it.done }.toFloat() / items.size
}
