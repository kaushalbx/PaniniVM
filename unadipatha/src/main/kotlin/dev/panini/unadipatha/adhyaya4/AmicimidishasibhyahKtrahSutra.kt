package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.163 अमिचिमिदिशसिभ्यः क्त्रः: आन्त्र, चित्र, मित्र, शस्त्र. */
object AmicimidishasibhyahKtrahSutra : UnadiShabdaSutra(
    number = "4.163", text = "अमिचिमिदिशसिभ्यः क्त्रः", pratyaya = "क्त्र", surface = "त्र",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.0536", "अम्", "आन्त्र", "आँत", setOf(Linga.NAPUMSAKA), stem = "आन्"),
        UnadiWord("05.0005", "चि", "चित्र", "चित्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0004", "मि", "मित्र", "मित्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0828", "शस्", "शस्त्र", "शस्त्र", setOf(Linga.NAPUMSAKA)),
    ),
)
