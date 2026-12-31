package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.85 ह्रियः कुक् रश्च लो वा: ह्रीकु, ह्लीकु. */
object HriyahKukRashcaLoVaSutra : UnadiShabdaSutra(
    number = "3.85", text = "ह्रियः कुक् रश्च लो वा", pratyaya = "कुक्", surface = "उ",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के र् को विकल्प से ल् होता है।",
    words = listOf(
        UnadiWord("03.0003", "ह्री", "ह्रीकु", "लज्जाशील", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), surface = "कु"),
        UnadiWord("03.0003", "ह्री", "ह्लीकु", "लज्जाशील", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "ह्ली", surface = "कु"),
    ),
)
