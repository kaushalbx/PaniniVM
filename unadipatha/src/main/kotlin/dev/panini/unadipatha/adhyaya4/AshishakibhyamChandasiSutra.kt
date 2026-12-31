package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.146 अशिशकिभ्यां छन्दसि: अश्मन्, शक्मन्. */
object AshishakibhyamChandasiSutra : UnadiShabdaSutra(
    number = "4.146", text = "अशिशकिभ्यां छन्दसि", pratyaya = "मनिन्", surface = "मन्",
    itMarkers = setOf(ItMarker.N),
    note = "वेद में।",
    words = listOf(
        UnadiWord("05.0020", "अश्", "अश्मन्", "पत्थर", setOf(Linga.PUMS)),
        UnadiWord("05.0017", "शक्", "शक्मन्", "इन्द्र", setOf(Linga.PUMS)),
    ),
)
