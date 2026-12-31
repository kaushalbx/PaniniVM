package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.63 चिक् च: स्रुच्. */
object CikCaSutra : UnadiShabdaSutra(
    number = "2.63", text = "चिक् च", pratyaya = "चिक्", surface = "च्",
    itMarkers = setOf(ItMarker.KIT),
    note = "चिक् का इ उच्चारण के लिए है।",
    words = listOf(
        UnadiWord("01.1090", "स्रु", "स्रुच्", "यज्ञ की कलछी", setOf(Linga.STRI)),
    ),
)
