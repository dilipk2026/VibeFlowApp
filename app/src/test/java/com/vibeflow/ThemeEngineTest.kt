package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.themes.ThemeConfig
import com.vibeflow.themes.ThemeManager
import com.vibeflow.themes.ThemeRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ThemeEngineTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testThemeRepositoryReturns12Themes() {
        val themes = ThemeRepository.getAllThemes()
        assertNotNull(themes)
        assertEquals(12, themes.size)

        val lightThemes = ThemeRepository.getThemesByCategory("Light")
        assertTrue(lightThemes.isNotEmpty())

        val amoledThemes = ThemeRepository.getThemesByCategory("AMOLED")
        assertTrue(amoledThemes.isNotEmpty())

        val defaultTheme = ThemeRepository.getThemeById("midnight_purple")
        assertNotNull(defaultTheme)
        assertEquals("Midnight Glass", defaultTheme.displayName)
    }

    @Test
    fun testThemeManagerPersistenceAndFallback() {
        ThemeManager.setGlobalThemeKey(context, "aurora")
        val activeConfig = ThemeManager.getGlobalThemeConfig(context)
        assertEquals("aurora", activeConfig.id)
        assertEquals("Aurora Mint", activeConfig.displayName)

        // Invalid key fallback
        val invalidConfig = ThemeRepository.getThemeById("invalid_key_123")
        assertEquals("midnight_purple", invalidConfig.id)
    }

    @Test
    fun testScheduledThemeToggle() {
        ThemeManager.setScheduledThemeEnabled(context, true)
        assertTrue(ThemeManager.isScheduledThemeEnabled(context))

        ThemeManager.setScheduledThemeEnabled(context, false)
        org.junit.Assert.assertFalse(ThemeManager.isScheduledThemeEnabled(context))
    }
}
