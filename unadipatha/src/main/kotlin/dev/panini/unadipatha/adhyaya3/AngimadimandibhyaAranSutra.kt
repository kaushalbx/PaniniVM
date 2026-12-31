package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.134 अङ्गिमदिमन्दिभ्य आरन्: अङ्गार, मदार, मन्दार. */
object AngimadimandibhyaAranSutra : UnadiShabdaSutra(
    number = "3.134", text = "अङ्गिमदिमन्दिभ्य आरन्", pratyaya = "आरन्", surface = "आर",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.0155", "अङ्ग्", "अङ्गार", "अंगारा", setOf(Linga.PUMS)),
        UnadiWord("04.0105", "मद्", "मदार", "सूअर", setOf(Linga.PUMS)),
        UnadiWord("01.0013", "मन्द्", "मन्दार", "मदार", setOf(Linga.PUMS)),
    ),
)
