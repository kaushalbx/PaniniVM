package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.21 कृतेश्छः क्रू च: कृच्छ्र, क्रूर. */
object KrteshchahKruCaSutra : UnadiShabdaSutra(
    number = "2.21", text = "कृतेश्छः क्रू च", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के अन्त्य को छ् अथवा पूरे धातु को क्रू आदेश होता है।",
    words = listOf(
        UnadiWord("06.0171", "कृत्", "कृच्छ्र", "कष्ट", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "कृच्छ्"),
        UnadiWord("06.0171", "कृत्", "क्रूर", "निर्दय", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "क्रू"),
    ),
)
