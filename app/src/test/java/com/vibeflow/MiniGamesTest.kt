package com.vibeflow

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.vibeflow.games.GameStatsManager
import com.vibeflow.games.GamesActivity
import com.vibeflow.games.game2048.Game2048Activity
import com.vibeflow.games.memory.MemoryMatchActivity
import com.vibeflow.games.numberpuzzle.NumberPuzzleActivity
import com.vibeflow.games.reaction.ReactionTestActivity
import com.vibeflow.games.sudoku.SudokuActivity
import com.vibeflow.games.tictactoe.TicTacToeActivity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class MiniGamesTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun testGameStatsManagerPersistence() {
        GameStatsManager.saveHighScore(context, "2048", 2048)
        assertEquals(2048, GameStatsManager.getHighScore(context, "2048"))

        GameStatsManager.saveBestTimeMs(context, "reaction", 245L)
        assertEquals(245L, GameStatsManager.getBestTimeMs(context, "reaction"))
    }

    @Test
    fun testGamesActivityCreation() {
        val controller = Robolectric.buildActivity(GamesActivity::class.java).setup()
        val activity = controller.get()
        assertNotNull(activity)
    }

    @Test
    fun testAllGamesActivitiesCreation() {
        assertNotNull(Robolectric.buildActivity(TicTacToeActivity::class.java).setup().get())
        assertNotNull(Robolectric.buildActivity(Game2048Activity::class.java).setup().get())
        assertNotNull(Robolectric.buildActivity(SudokuActivity::class.java).setup().get())
        assertNotNull(Robolectric.buildActivity(MemoryMatchActivity::class.java).setup().get())
        assertNotNull(Robolectric.buildActivity(ReactionTestActivity::class.java).setup().get())
        assertNotNull(Robolectric.buildActivity(NumberPuzzleActivity::class.java).setup().get())
    }
}
