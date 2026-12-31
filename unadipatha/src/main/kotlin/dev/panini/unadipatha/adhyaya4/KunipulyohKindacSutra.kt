package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.85 कुणिपुल्योः किन्दच्: कुणिन्द, पुलिन्द. */
object KunipulyohKindacSutra : UnadiShabdaSutra(
    number = "4.85", text = "कुणिपुल्योः किन्दच्", pratyaya = "किन्दच्", surface = "इन्द",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("06.0061", "कुण्", "कुणिन्द", "शब्द", setOf(Linga.PUMS)),
        UnadiWord("01.0975", "पुल्", "पुलिन्द", "एक जाति", setOf(Linga.PUMS)),
    ),
)
