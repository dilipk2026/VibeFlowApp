package com.vibeflow

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.data.database.AppDatabase
import com.vibeflow.data.entity.HabitEntity
import com.vibeflow.data.entity.StickyNoteEntity
import com.vibeflow.data.entity.TaskEntity
import com.vibeflow.ui.todo.FocusTimerManager
import com.vibeflow.widget.ClockAlarmWidgetProvider
import com.vibeflow.widget.DashboardWidgetProvider
import com.vibeflow.widget.FocusTimerWidgetProvider
import com.vibeflow.widget.HabitsWidgetProvider
import com.vibeflow.widget.MusicWidgetProvider
import com.vibeflow.widget.NotesWidgetProvider
import com.vibeflow.widget.TodoWidgetProvider
import com.vibeflow.widget.WidgetUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import java.util.concurrent.Executors

@RunWith(RobolectricTestRunner::class)
class WidgetSuiteTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testWidgetUtilsConfigPersistence() {
        val appWidgetId = 501
        WidgetUtils.saveWidgetConfig(context, appWidgetId, "ocean_blue", 123L)

        val bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId)
        assertEquals(R.drawable.widget_bg_blue, bgDrawable)

        val selectedNoteId = WidgetUtils.getSelectedNoteId(context, appWidgetId)
        assertEquals(123L, selectedNoteId)
    }

    @Test
    fun testTodoWidgetProvider() {
        Executors.newSingleThreadExecutor().submit {
            val db = AppDatabase.getDatabase(context)
            val task = TaskEntity("Widget Task", "Desc", 2, 1000L, 2000L)
            db.taskDao().insert(task)

            val tasks = db.taskDao().getAllTasksSync()
            assertNotNull(tasks)
            assertTrue(tasks.isNotEmpty())
        }.get()

        val manager = AppWidgetManager.getInstance(context)
        bindWidgetId(manager, 101, TodoWidgetProvider::class.java)
        TodoWidgetProvider.updateAppWidget(context, manager, 101)
    }

    @Test
    fun testMusicWidgetProvider() {
        val manager = AppWidgetManager.getInstance(context)
        bindWidgetId(manager, 201, MusicWidgetProvider::class.java)
        MusicWidgetProvider.updateAppWidget(context, manager, 201)
        assertNotNull(manager)
    }

    @Test
    fun testClockAlarmWidgetProvider() {
        val manager = AppWidgetManager.getInstance(context)
        bindWidgetId(manager, 301, ClockAlarmWidgetProvider::class.java)
        ClockAlarmWidgetProvider.updateAppWidget(context, manager, 301)
        assertNotNull(manager)
    }

    @Test
    fun testFocusTimerManagerAndWidget() {
        val timer = FocusTimerManager.getInstance()
        timer.setDuration(context, 15 * 60 * 1000L, "Short Break")
        assertEquals("15:00", timer.getFormattedTime())

        val manager = AppWidgetManager.getInstance(context)
        bindWidgetId(manager, 401, FocusTimerWidgetProvider::class.java)
        FocusTimerWidgetProvider.updateAppWidget(context, manager, 401)
    }

    @Test
    fun testNotesWidgetProvider() {
        var noteId = -1L
        Executors.newSingleThreadExecutor().submit {
            val db = AppDatabase.getDatabase(context)
            val note = StickyNoteEntity("Widget Sticky Note", "#FFF59D", 2000L)
            noteId = db.stickyNoteDao().insert(note)
            val savedNote = db.stickyNoteDao().getNoteByIdSync(noteId)
            assertNotNull(savedNote)
            assertEquals("Widget Sticky Note", savedNote!!.content)
        }.get()

        WidgetUtils.saveWidgetConfig(context, 501, "sunset_glow", noteId)

        val manager = AppWidgetManager.getInstance(context)
        bindWidgetId(manager, 501, NotesWidgetProvider::class.java)
        NotesWidgetProvider.updateAppWidget(context, manager, 501)
    }

    @Test
    fun testHabitsWidgetProvider() {
        Executors.newSingleThreadExecutor().submit {
            val db = AppDatabase.getDatabase(context)
            val habit = HabitEntity("Widget Habit", 5, 2000L)
            db.habitDao().insert(habit)

            val habits = db.habitDao().getAllHabitsSync()
            assertNotNull(habits)
            assertTrue(habits.isNotEmpty())
        }.get()

        val manager = AppWidgetManager.getInstance(context)
        bindWidgetId(manager, 601, HabitsWidgetProvider::class.java)
        HabitsWidgetProvider.updateAppWidget(context, manager, 601)
    }

    @Test
    fun testDashboardWidgetProvider() {
        val manager = AppWidgetManager.getInstance(context)
        bindWidgetId(manager, 701, DashboardWidgetProvider::class.java)
        DashboardWidgetProvider.updateAppWidget(context, manager, 701)
        assertNotNull(manager)
    }

    private fun bindWidgetId(manager: AppWidgetManager, widgetId: Int, providerClass: Class<*>) {
        val shadowManager = Shadows.shadowOf(manager)
        val providerInfo = android.appwidget.AppWidgetProviderInfo()
        providerInfo.provider = ComponentName(context, providerClass)
        providerInfo.initialLayout = R.layout.widget_todo_large
        shadowManager.addInstalledProvider(providerInfo)
        shadowManager.bindAppWidgetId(widgetId, providerInfo.provider)
    }
}
