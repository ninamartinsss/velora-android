package com.velora.app
import org.junit.Test
import org.junit.Assert.*
class TasksTest {
 @Test fun addTrims() { assertEquals("Read", Tasks.add(emptyList(), "1", " Read ").single().title) }
 @Test(expected = IllegalArgumentException::class) fun rejectsBlank() { Tasks.add(emptyList(), "1", " ") }
 @Test fun toggleAndFilter() { val a = Tasks.toggle(listOf(Task("1", "Read"), Task("2", "Walk")), "1"); assertEquals(1, Tasks.visible(a, Filter.DONE).size); assertEquals(0.5f, Tasks.progress(a), 0f) }
 @Test fun remove() { assertTrue(Tasks.remove(listOf(Task("1", "Read")), "1").isEmpty()) }
 @Test fun emptyProgress() { assertEquals(0f, Tasks.progress(emptyList()), 0f) }
}
