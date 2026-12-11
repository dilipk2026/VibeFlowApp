package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.data.AnalyticsManager
import com.vibeflow.data.database.AppDatabase
import com.vibeflow.data.entity.TaskEntity
import com.vibeflow.player.AmbientSoundManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.util.concurrent.Executors

@RunWith(RobolectricTestRunner::class)
class NewFeaturesTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testAnalyticsManagerComputation() {
        Executors.newSingleThreadExecutor().submit {
            val db = AppDatabase.getDatabase(context)
            db.taskDao().insert(TaskEntity("Analytics Task 1", "Desc", 1, 1000L, 2000L))
            db.taskDao().insert(TaskEntity("Analytics Task 2", "Desc", 3, 1000L, 2000L))

            val result = AnalyticsManager.computeAnalyticsSync(context)
            assertNotNull(result)
            assertTrue(result.score in 10..100)
            assertNotNull(result.aiRecommendation)
            assertTrue(result.aiRecommendation.isNotEmpty())
        }.get()
    }

    @Test
    fun testAmbientSoundManagerVolume() {
        val soundManager = AmbientSoundManager.getInstance()
        soundManager.setVolume(0.8f)
        assertEquals(0.8f, soundManager.volume, 0.01f)
    }
}
