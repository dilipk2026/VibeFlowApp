package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.permissions.PermissionManager
import com.vibeflow.permissions.PermissionModel
import com.vibeflow.permissions.PermissionRepository
import com.vibeflow.permissions.PermissionStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class PermissionSystemTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testOnboardingCompletionState() {
        assertFalse(PermissionRepository.hasCompletedOnboarding(context))
        PermissionRepository.setCompletedOnboarding(context, true)
        assertTrue(PermissionRepository.hasCompletedOnboarding(context))
    }

    @Test
    fun testPermissionRepositoryReturnsAppPermissions() {
        val permissions = PermissionRepository.getAppPermissions(context)
        assertNotNull(permissions)
        assertTrue(permissions.isNotEmpty())

        val audioPerm = permissions.find { it.id == "READ_MEDIA_AUDIO" }
        assertNotNull(audioPerm)
        assertTrue(audioPerm!!.isOptional)

        val safPerm = permissions.find { it.id == "SAF_STORAGE" }
        assertNotNull(safPerm)
    }

    @Test
    fun testPermissionRequestedFlagPersistence() {
        val permId = "POST_NOTIFICATIONS"
        assertFalse(PermissionRepository.hasBeenRequestedBefore(context, permId))
        PermissionRepository.markAsRequested(context, permId)
        assertTrue(PermissionRepository.hasBeenRequestedBefore(context, permId))
    }

    @Test
    fun testPermissionManagerCheckStatus() {
        val model = PermissionModel(
            "CALENDAR_TEST",
            "Calendar Sync",
            "Test description",
            "Test consequence",
            android.Manifest.permission.READ_CALENDAR,
            R.drawable.ic_perm_calendar,
            true,
            26,
            0,
            PermissionStatus.DENIED
        )

        val status = PermissionManager.checkPermissionStatus(context, model)
        assertNotNull(status)
    }
}
