package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.30 जनेष्टन् लोपश्च: जटा. */
object JaneshtanLopashcaSutra : UnadiShabdaSutra(
    number = "5.30", text = "जनेष्टन् लोपश्च", pratyaya = "टन्", surface = "ट",
    itMarkers = setOf(ItMarker.N),
    note = "अन्त्य का लोप होता है।",
    words = listOf(
        UnadiWord("04.0044", "जन्", "जटा", "जटा", setOf(Linga.STRI), stem = "ज"),
    ),
)
