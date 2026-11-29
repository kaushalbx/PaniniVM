package dev.panini.unadipatha

import kotlin.test.Test
import kotlin.test.assertEquals

/** 1.120 गन् गम्यद्योः: the sūtra's own it-analysis and root morphology reach the Aṣṭādhyāyī derivation. */
class UnadiRootMorphologyBridgeTest {
    @Test fun `the stated affix surface is not re-analysed by 1_3_8 and the stated substitution applies`() {
        // गन्: न् is it, ग stays (1.3.8 would otherwise take it); गम् → गङ् by the sūtra's म् → ङ्.
        val ganga = UnadiDerivationEngine.derive("गमॢँ", "गन्")
        assertEquals("गङ्ग", ganga.final.surface)
        assertEquals(false, ganga.applications.any { it.sutra == "1.3.8" })
        assertEquals("अद्ग", UnadiDerivationEngine.derive("अदँ", "गन्").final.surface)
    }
}
