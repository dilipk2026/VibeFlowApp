package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.permissions.PermissionRepository
import com.vibeflow.ui.onboarding.OnboardingActivity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class OnboardingSystemTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testOnboardingCompletionPersistence() {
        PermissionRepository.setCompletedOnboarding(context, false)
        assertFalse(PermissionRepository.hasCompletedOnboarding(context))

        PermissionRepository.setCompletedOnboarding(context, true)
        assertTrue(PermissionRepository.hasCompletedOnboarding(context))
    }

    @Test
    fun testPermissionGuideSkipAll() {
        val permissions = PermissionRepository.getAppPermissions(context)
        for (model in permissions) {
            PermissionRepository.markAsRequested(context, model.id)
            assertTrue(PermissionRepository.hasBeenRequestedBefore(context, model.id))
        }
    }

    @Test
    fun testOnboardingActivityCreation() {
        val controller = Robolectric.buildActivity(OnboardingActivity::class.java).setup()
        val activity = controller.get()
        assertNotNull(activity)
    }
}
