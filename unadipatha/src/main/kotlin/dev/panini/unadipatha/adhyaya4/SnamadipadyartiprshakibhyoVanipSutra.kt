package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.112 स्नामदिपद्यर्तिपॄशकिभ्यो वनिप्: स्नावन्, मद्वन्, पद्वन्, अर्वन्. */
object SnamadipadyartiprshakibhyoVanipSutra : UnadiShabdaSutra(
    number = "4.112", text = "स्नामदिपद्यर्तिपॄशकिभ्यो वनिप्", pratyaya = "वनिप्", surface = "वन्",
    itMarkers = setOf(ItMarker.P),
    words = listOf(
        UnadiWord("02.0047", "स्ना", "स्नावन्", "रसिक", setOf(Linga.PUMS)),
        UnadiWord("04.0105", "मद्", "मद्वन्", "शिव", setOf(Linga.PUMS)),
        UnadiWord("04.0065", "पद्", "पद्वन्", "मार्ग", setOf(Linga.PUMS)),
        UnadiWord("01.1086", "ऋ", "अर्वन्", "घोड़ा, निन्दित", setOf(Linga.PUMS)),
        UnadiWord("03.0004", "पॄ", "पर्वन्", "गाँठ, पर्व", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0017", "शक्", "शक्वन्", "हाथी", setOf(Linga.PUMS)),
    ),
)
