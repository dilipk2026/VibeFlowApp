package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.data.entity.SubtaskModel
import com.vibeflow.data.entity.TaskEntity
import com.vibeflow.ui.todo.RecurringTaskManager
import com.vibeflow.ui.todo.TaskAnalyticsManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.util.ArrayList

@RunWith(RobolectricTestRunner::class)
class AdvancedTaskSystemTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testTaskEntitySchemaAndDefaults() {
        val task = TaskEntity("Test Task", "Description", 2, System.currentTimeMillis() + 86400000L, System.currentTimeMillis())
        assertEquals("Personal", task.category)
        assertEquals("None", task.repeatSchedule)
        assertEquals("[]", task.subtasksJson)
        assertEquals("#7C3AED", task.colorLabel)
    }

    @Test
    fun testRecurringTaskManagerNextOccurrence() {
        val task = TaskEntity("Daily Workout", "Exercise", 1, System.currentTimeMillis(), System.currentTimeMillis())
        task.repeatSchedule = "Daily"

        val nextTask = RecurringTaskManager.createNextOccurrence(task)
        assertNotNull(nextTask)
        assertEquals("Daily Workout", nextTask?.title)
        assertEquals("Daily", nextTask?.repeatSchedule)
        assertTrue((nextTask?.dueDate ?: 0) > task.dueDate)
    }

    @Test
    fun testTaskAnalyticsCalculator() {
        val list = ArrayList<TaskEntity>()

        val t1 = TaskEntity("Task 1", "", 1, 0, 0)
        t1.isCompleted = true
        list.add(t1)

        val t2 = TaskEntity("Task 2", "", 2, 0, 0)
        t2.isCompleted = false
        list.add(t2)

        val stats = TaskAnalyticsManager.calculateStats(list)
        assertEquals(2, stats.totalTasks)
        assertEquals(1, stats.completedTasks)
        assertEquals(1, stats.pendingTasks)
        assertEquals(50, stats.completionPercentage)
    }
}
