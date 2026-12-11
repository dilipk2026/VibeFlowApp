package com.vibeflow

import android.content.Context
import android.net.Uri
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.data.media.Song
import com.vibeflow.player.FullMusicPlayerActivity
import com.vibeflow.player.PlaylistManager
import com.vibeflow.player.SleepTimerManager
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
class AdvancedMusicPlayerTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testSongModelAttributes() {
        val song = Song(101L, "Synthwave Flow", "Cyber Artist", "Neon Album", 210000L, Uri.EMPTY, Uri.EMPTY)
        assertEquals("Synthwave Flow", song.title)
        assertEquals("Cyber Artist", song.artist)
        assertEquals("Neon Album", song.album)
        assertEquals(210000L, song.duration)
    }

    @Test
    fun testPlaylistManagerOperations() {
        PlaylistManager.createPlaylist(context, "Focus Beats")
        val playlists = PlaylistManager.getPlaylists(context)
        assertTrue(playlists.contains("Focus Beats"))

        PlaylistManager.addSongToPlaylist(context, "Focus Beats", "content://media/external/audio/media/101")
        val songs = PlaylistManager.getSongsInPlaylist(context, "Focus Beats")
        assertEquals(1, songs.size)

        PlaylistManager.deletePlaylist(context, "Focus Beats")
        assertFalse(PlaylistManager.getPlaylists(context).contains("Focus Beats"))
    }

    @Test
    fun testSleepTimerState() {
        SleepTimerManager.startTimer(context, 60000L, null)
        assertTrue(SleepTimerManager.isRunning())

        SleepTimerManager.cancelTimer()
        assertFalse(SleepTimerManager.isRunning())
    }

    @Test
    fun testFullPlayerActivityCreation() {
        val controller = Robolectric.buildActivity(FullMusicPlayerActivity::class.java).setup()
        val activity = controller.get()
        assertNotNull(activity)
    }
}
