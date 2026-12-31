package dev.panini.unadipatha

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UnadiDerivationEngineTest {

    @Test
    fun testDeriveUnadiForKruAndUn() {
        val result = UnadiDerivationEngine.derive("कृ", "उण्")
        assertTrue(result.applications.isNotEmpty() || result.final.surface.isNotEmpty())
        assertEquals("dhatu_1", result.initial.terms.first().id)
        assertEquals("उण्", result.initial.terms[1].upadesha)
        assertEquals("कारु", result.final.surface)
    }

    @Test
    fun testDeriveUnadiForPaaAndTrc() {
        val result = UnadiDerivationEngine.derive("पा", "तृच्")
        assertTrue(result.initial.terms.size == 2)
        assertEquals("तृच्", result.initial.terms[1].upadesha)
        assertEquals("पितृ", result.final.surface)
    }
}
