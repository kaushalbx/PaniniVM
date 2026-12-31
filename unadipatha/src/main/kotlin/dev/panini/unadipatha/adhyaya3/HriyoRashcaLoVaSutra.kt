package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.48 ह्रियो रश्च लो वा: ह्रीका, ह्लीका. */
object HriyoRashcaLoVaSutra : UnadiShabdaSutra(
    number = "3.48", text = "ह्रियो रश्च लो वा", pratyaya = "कन्", surface = "क",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "र् को विकल्प से ल् होता है।",
    words = listOf(
        UnadiWord("03.0003", "ह्री", "ह्रीका", "लज्जा", setOf(Linga.STRI)),
        UnadiWord("03.0003", "ह्री", "ह्लीका", "लज्जा", setOf(Linga.STRI), stem = "ह्ली"),
    ),
)
