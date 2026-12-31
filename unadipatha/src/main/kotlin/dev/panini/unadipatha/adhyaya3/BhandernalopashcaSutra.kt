package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.130 भन्देर्नलोपश्च: भदन्त. */
object BhandernalopashcaSutra : UnadiShabdaSutra(
    number = "3.130", text = "भन्देर्नलोपश्च", pratyaya = "झच्", surface = "अन्त",
    itMarkers = setOf(ItMarker.CIT, ItMarker.SH),
    note = "धातु के न् का लोप होता है।",
    words = listOf(
        UnadiWord("01.0012", "भन्द्", "भदन्त", "बौद्ध भिक्षु", setOf(Linga.PUMS), stem = "भद्"),
    ),
)
