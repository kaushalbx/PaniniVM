package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.77 उन्देर्नलोपश्च: ओदन. */
object UndernalopashcaSutra : UnadiShabdaSutra(
    number = "2.77", text = "उन्देर्नलोपश्च", pratyaya = "युच्", surface = "अन",
    itMarkers = setOf(ItMarker.CIT),
    note = "धातु के न् का लोप होता है।",
    words = listOf(
        UnadiWord("07.0020", "उन्द्", "ओदन", "भात", setOf(Linga.PUMS), stem = "उद्"),
    ),
)
