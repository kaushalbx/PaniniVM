package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.90 दुतनिभ्यां दीर्घश्च: दूत, तात. */
object DutanibhyamDirghashcaSutra : UnadiShabdaSutra(
    number = "3.90", text = "दुतनिभ्यां दीर्घश्च", pratyaya = "क्त", surface = "त",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के स्वर को दीर्घ होता है।",
    words = listOf(
        UnadiWord("05.0011", "दु", "दूत", "दूत", setOf(Linga.PUMS), stem = "दू"),
        UnadiWord("08.0001", "तन्", "तात", "पिता", setOf(Linga.PUMS), stem = "ता"),
    ),
)
