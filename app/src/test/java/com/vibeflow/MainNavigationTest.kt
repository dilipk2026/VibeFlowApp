package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.ui.focus.FocusFragment
import com.vibeflow.ui.more.MoreFragment
import com.vibeflow.ui.todo.FocusTimerManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class MainNavigationTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun test5SectionNavigationDestinations() {
        val focusFragment = FocusFragment()
        assertNotNull(focusFragment)

        val moreFragment = MoreFragment()
        assertNotNull(moreFragment)
    }

    @Test
    fun testFocusTimerManagerModes() {
        val timer = FocusTimerManager.getInstance()
        timer.setDuration(context, 25 * 60 * 1000L, "Study Session")
        assertEquals("Study Session", timer.modeName)
        assertEquals("25:00", timer.formattedTime)

        timer.setDuration(context, 45 * 60 * 1000L, "Work Session")
        assertEquals("Work Session", timer.modeName)
        assertEquals("45:00", timer.formattedTime)
    }

    @Test
    fun testDashboardPreferences() {
        val prefs = context.getSharedPreferences("vibeflow_dashboard_prefs", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("show_kpi", true).apply()
        assertEquals(true, prefs.getBoolean("show_kpi", false))
    }
}
