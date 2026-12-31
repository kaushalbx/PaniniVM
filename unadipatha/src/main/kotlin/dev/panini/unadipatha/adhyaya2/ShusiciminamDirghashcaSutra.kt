package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.26 शुसिचिमीनां दीर्घश्च: शूर, सीर, चीर, मीर. */
object ShusiciminamDirghashcaSutra : UnadiShabdaSutra(
    number = "2.26", text = "शुसिचिमीनां दीर्घश्च", pratyaya = "क्रन्", surface = "र",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु के स्वर को दीर्घ होता है।",
    words = listOf(
        UnadiWord(null, "शु", "शूर", "वीर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "शू"),
        UnadiWord("05.0002", "सि", "सीर", "हल", setOf(Linga.NAPUMSAKA), stem = "सी"),
        UnadiWord("05.0005", "चि", "चीर", "वस्त्र", setOf(Linga.NAPUMSAKA), stem = "ची"),
        UnadiWord("05.0004", "मि", "मीर", "समुद्र", setOf(Linga.PUMS), stem = "मी"),
    ),
)
