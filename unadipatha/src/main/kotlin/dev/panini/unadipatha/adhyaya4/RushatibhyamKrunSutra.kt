package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.103 रुशातिभ्यां क्रुन्: रुरु, शत्रु. */
object RushatibhyamKrunSutra : UnadiShabdaSutra(
    number = "4.103", text = "रुशातिभ्यां क्रुन्", pratyaya = "क्रुन्", surface = "रु",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("02.0028", "रु", "रुरु", "एक मृग", setOf(Linga.PUMS)),
        UnadiWord("01.0991", "शद्", "शत्रु", "शत्रु", setOf(Linga.PUMS), stem = "शत्"),
    ),
)
