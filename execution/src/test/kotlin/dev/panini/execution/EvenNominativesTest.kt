package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

class EvenNominativesTest {
    private fun at(name: String, value: String) = "$value $name + ङि स्था + णिच् + लोट् + सिप् ।\n"
    private val both = at("भाजक", "पञ्चन् + शस्") + at("शेष", "द्वि + औट्")
    private val even = "भाजक + सुँ शेष + सुँ भू + लोट् + तिप्"

    @Test fun `two names already set could be exchanged`() {
        val found = EvenNominatives.find("$both$even ।").single()
        assertEquals("शेष + अम् भाजक + ङि स्था + णिच् + लोट् + सिप्", found.inCases)
        assertEquals(even, "$both$even ।".substring(found.start, found.endExclusive))
        val show = "\nभाजक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(PaniniVM().evalScript("$both$even ।$show").last(), PaniniVM().evalScript("$both${found.inCases} ।$show").last())
    }

    @Test fun `a new name or a number is no such case`() {
        assertEquals(emptyList(), EvenNominatives.find(at("शेष", "द्वि + औट्") + "$even ।"))
        assertEquals(emptyList(), EvenNominatives.find(both + "भाजक + सुँ एक + सुँ भू + लोट् + तिप् ।"))
    }
}
