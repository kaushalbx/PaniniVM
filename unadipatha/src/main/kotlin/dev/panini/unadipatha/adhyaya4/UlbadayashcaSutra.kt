package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.95 उल्बादयश्च: उल्ब, शुल्ब, बिम्ब. */
object UlbadayashcaSutra : UnadiShabdaSutra(
    number = "4.95", text = "उल्बादयश्च", pratyaya = "बन्", surface = "ब",
    itMarkers = setOf(ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("04.0135", "उच्", "उल्ब", "गर्भ की झिल्ली", setOf(Linga.PUMS), stem = "उल्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0210", "शुच्", "शुल्ब", "ताँबा", setOf(Linga.NAPUMSAKA), stem = "शुल्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("02.0043", "वी", "बिम्ब", "बिम्ब", setOf(Linga.NAPUMSAKA), stem = "बिम्", barred = setOf("7.3.84", "7.3.86")),
    ),
)
