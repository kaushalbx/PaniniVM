package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.122 कॄशॄशलिकलिगर्दिभ्योऽभच्: करभ, शरभ, शलभ, कलभ. */
object KrshrshalikaligardibhyobhacSutra : UnadiShabdaSutra(
    number = "3.122", text = "कॄशॄशलिकलिगर्दिभ्योऽभच्", pratyaya = "अभच्", surface = "अभ",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "करभ", "ऊँट का बच्चा", setOf(Linga.PUMS)),
        UnadiWord("09.0015", "शॄ", "शरभ", "शरभ", setOf(Linga.PUMS)),
        UnadiWord("01.0563", "शल्", "शलभ", "पतंगा", setOf(Linga.PUMS)),
        UnadiWord("01.0570", "कल्", "कलभ", "हाथी का बच्चा", setOf(Linga.PUMS)),
        UnadiWord("01.0059", "गर्द्", "गर्दभ", "गधा", setOf(Linga.PUMS)),
    ),
)
