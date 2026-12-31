package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.64 तनोतेरनश्च वः: त्वच्. */
object TanoteranashcaVahSutra : UnadiShabdaSutra(
    number = "2.64", text = "तनोतेरनश्च वः", pratyaya = "चिक्", surface = "च्",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के अन् को व आदेश होता है।",
    words = listOf(
        UnadiWord("08.0001", "तन्", "त्वच्", "खाल", setOf(Linga.STRI), stem = "त्व"),
    ),
)
