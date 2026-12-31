package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.186 कुटिकुषिभ्यां क्मलन्: कुड्मल, कुष्मल. */
object KutikushibhyamKmalanSutra : UnadiShabdaSutra(
    number = "4.186", text = "कुटिकुषिभ्यां क्मलन्", pratyaya = "क्मलन्", surface = "मल",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "ट् को ड् होता है।",
    words = listOf(
        UnadiWord("06.0093", "कुट्", "कुड्मल", "कली", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "कुड्"),
        UnadiWord("09.0054", "कुष्", "कुष्मल", "काटने योग्य", setOf(Linga.NAPUMSAKA)),
    ),
)
