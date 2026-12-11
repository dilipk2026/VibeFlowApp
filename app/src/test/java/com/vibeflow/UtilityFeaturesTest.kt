package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.data.BackupManager
import com.vibeflow.data.entity.AlarmEntity
import com.vibeflow.data.entity.FocusSessionEntity
import com.vibeflow.data.entity.HabitEntity
import com.vibeflow.data.entity.JournalEntity
import com.vibeflow.data.entity.StickyNoteEntity
import com.vibeflow.data.entity.TaskEntity
import com.vibeflow.ui.more.AboutDialog
import com.vibeflow.ui.more.MoreFragment
import com.vibeflow.ui.more.WidgetGuideDialog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.util.ArrayList

@RunWith(RobolectricTestRunner::class)
class UtilityFeaturesTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testFullBackupExportAndParse() {
        val tasks = ArrayList<TaskEntity>()
        tasks.add(TaskEntity("Backup Task", "Desc", 1, 0, 0))

        val notes = ArrayList<StickyNoteEntity>()
        notes.add(StickyNoteEntity("Important Note", "#FFF59D", 0))

        val habits = ArrayList<HabitEntity>()
        habits.add(HabitEntity("Morning Run", 5, 0))

        val journals = ArrayList<JournalEntity>()
        journals.add(JournalEntity("Journal Entry", "Great day", "Happy", 0))

        val sessions = ArrayList<FocusSessionEntity>()
        sessions.add(FocusSessionEntity("Study", 25, 0, true))

        val alarms = ArrayList<AlarmEntity>()
        alarms.add(AlarmEntity("Wakeup", 7, 0, true, "Daily", 0))

        val json = BackupManager.exportFullBackupToJson(tasks, notes, habits, journals, sessions, alarms)
        assertNotNull(json)
        assertTrue(json.contains("Backup Task"))
        assertTrue(json.contains("Important Note"))

        val parsed = BackupManager.parseFullBackupJson(json)
        assertNotNull(parsed)
        assertEquals(1, parsed.tasks.size)
        assertEquals("Backup Task", parsed.tasks[0].title)
        assertEquals(1, parsed.notes.size)
        assertEquals("Important Note", parsed.notes[0].content)
        assertEquals(1, parsed.habits.size)
        assertEquals("Morning Run", parsed.habits[0].title)
        assertEquals(1, parsed.journals.size)
        assertEquals("Journal Entry", parsed.journals[0].title)
        assertEquals(1, parsed.sessions.size)
        assertEquals("Study", parsed.sessions[0].mode)
        assertEquals(1, parsed.alarms.size)
        assertEquals("Wakeup", parsed.alarms[0].title)
    }

    @Test
    fun testWidgetGuideAndAboutDialogInstantiation() {
        val widgetGuide = WidgetGuideDialog()
        assertNotNull(widgetGuide)

        val about = AboutDialog()
        assertNotNull(about)

        val moreFrag = MoreFragment()
        assertNotNull(moreFrag)
    }
}
