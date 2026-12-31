package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.54 त्रो रश्च लो वा: तरुण, तलुन. */
object TroRashcaLoVaSutra : UnadiShabdaSutra(
    number = "3.54", text = "त्रो रश्च लो वा", pratyaya = "उनन्", surface = "उन",
    itMarkers = setOf(ItMarker.N),
    note = "र् को विकल्प से ल् होता है।",
    words = listOf(
        UnadiWord("01.1124", "तॄ", "तरुण", "युवा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.1124", "तॄ", "तलुन", "युवा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "तल्"),
    ),
)
