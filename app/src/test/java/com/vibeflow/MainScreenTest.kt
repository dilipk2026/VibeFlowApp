package com.vibeflow

import com.vibeflow.data.BackupManager
import com.vibeflow.data.entity.TaskEntity
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class MainScreenTest {
    @Test
    fun testBackupExportAndParse() {
        val task = TaskEntity("Test Task", "Desc", 1, 1000L, 2000L)
        val json = BackupManager.exportTasksToJson(listOf(task))
        val parsed = BackupManager.parseJsonToTasks(json)
        assertEquals(1, parsed.size)
        assertEquals("Test Task", parsed[0].title)
    }
}
