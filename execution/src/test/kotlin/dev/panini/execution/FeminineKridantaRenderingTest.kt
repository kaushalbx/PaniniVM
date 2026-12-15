package dev.panini.execution

import kotlin.test.*

/** A participle with टाप् is rendered feminine; दा and ज्ञा take their sūtra forms before क्त. */
class FeminineKridantaRenderingTest {
    private fun line(source: String) = PvmUktiSadhaka().sadhayaLine(source)

    @Test fun `kta with tap declines feminine`() {
        assertEquals("ज्ञातां गृहाण ।", line("ज्ञा + क्त + टाप् + अम् ग्रहँ + श्ना + लोट् + सिप् ।"))
        assertEquals("दत्तां गृहाण ।", line("दा + क्त + टाप् + अम् ग्रहँ + श्ना + लोट् + सिप् ।"))
    }

    @Test fun `kta without tap stays neuter`() {
        assertEquals("प्रत्तं गृहाण ।", line("प्र + दा + क्त + अम् ग्रहँ + श्ना + लोट् + सिप् ।"))
    }
}
