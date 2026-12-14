package com.prism.music.playback

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** The notification's lyric line stays put just after a seek, so the scrubber isn't redrawn under the finger. */
class CarLyricsSeekHoldTest {
    @Test fun heldRightAfterASeek() {
        val seekAt = 10_000L
        assertTrue(CarLyrics.heldAfterSeek(seekAt + 100, seekAt + CarLyrics.SEEK_HOLD_MS))
    }

    @Test fun movesOnOnceTheHoldEnds() {
        val seekAt = 10_000L
        assertFalse(CarLyrics.heldAfterSeek(seekAt + CarLyrics.SEEK_HOLD_MS, seekAt + CarLyrics.SEEK_HOLD_MS))
    }

    @Test fun neverHeldWithoutASeek() {
        assertFalse(CarLyrics.heldAfterSeek(5_000L, 0L))
    }
}
