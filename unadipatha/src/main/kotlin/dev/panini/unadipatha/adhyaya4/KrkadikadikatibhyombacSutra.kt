package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.82 कृकदिकडिकटिभ्योऽम्बच्: करम्ब, कदम्ब, कडम्ब, कटम्ब. */
object KrkadikadikatibhyombacSutra : UnadiShabdaSutra(
    number = "4.82", text = "कृकदिकडिकटिभ्योऽम्बच्", pratyaya = "अबच्", surface = "अम्ब",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("08.0010", "कृ", "करम्ब", "मिश्रित", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord(null, "कद्", "कदम्ब", "कदम्ब", setOf(Linga.PUMS)),
        UnadiWord("01.0417", "कड्", "कडम्ब", "आगे का भाग", setOf(Linga.PUMS)),
        UnadiWord("01.0331", "कट्", "कटम्ब", "एक बाजा", setOf(Linga.PUMS)),
    ),
)
