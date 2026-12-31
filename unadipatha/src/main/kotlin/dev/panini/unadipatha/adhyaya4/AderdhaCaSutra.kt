package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.115 अदेर्ध च: अध्वन्. */
object AderdhaCaSutra : UnadiShabdaSutra(
    number = "4.115", text = "अदेर्ध च", pratyaya = "क्वनिप्", surface = "वन्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.P),
    note = "द् को ध् होता है।",
    words = listOf(
        UnadiWord("02.0001", "अद्", "अध्वन्", "मार्ग", setOf(Linga.PUMS), stem = "अध्"),
    ),
)
