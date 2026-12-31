package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.81 शकादिभ्योऽटन्: शकट, कङ्कट, देवट, करट. */
object ShakadibhyotanSutra : UnadiShabdaSutra(
    number = "4.81", text = "शकादिभ्योऽटन्", pratyaya = "अटन्", surface = "अट",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("05.0017", "शक्", "शकट", "गाड़ी", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("01.0099", "कङ्क्", "कङ्कट", "कवच", setOf(Linga.PUMS)),
        UnadiWord("01.0573", "देव्", "देवट", "शिल्पी", setOf(Linga.PUMS)),
        UnadiWord("06.0145", "कॄ", "करट", "कौआ", setOf(Linga.PUMS)),
    ),
)
