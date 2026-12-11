package com.vibeflow

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.data.database.AppDatabase
import com.vibeflow.data.entity.AlarmEntity
import com.vibeflow.data.entity.FocusSessionEntity
import com.vibeflow.ui.todo.FocusTimerManager
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class FocusAndAlarmsTest {

    private lateinit var context: Context
    private lateinit var db: AppDatabase

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun testFocusSessionEntityAndDao() {
        val session = FocusSessionEntity("Study Session", 25, System.currentTimeMillis(), true)
        val id = db.focusSessionDao().insert(session)
        assertTrue(id > 0)

        val sessions = db.focusSessionDao().getAllSessionsSync()
        assertNotNull(sessions)
        assertTrue(sessions.isNotEmpty())
    }

    @Test
    fun testAlarmEntityAndDao() {
        val alarm = AlarmEntity("Morning Focus", 7, 30, true, "Weekdays", System.currentTimeMillis())
        val id = db.alarmDao().insert(alarm)
        assertTrue(id > 0)

        val alarms = db.alarmDao().getAllAlarmsSync()
        assertNotNull(alarms)
        assertTrue(alarms.isNotEmpty())
        assertEquals("Morning Focus", alarms[0].title)
    }

    @Test
    fun testFocusTimerManagerFormattedTime() {
        val timer = FocusTimerManager.getInstance()
        timer.setDuration(context, 25 * 60 * 1000L, "Deep Work")
        assertEquals("Deep Work", timer.modeName)
        assertEquals("25:00", timer.formattedTime)
    }
}
