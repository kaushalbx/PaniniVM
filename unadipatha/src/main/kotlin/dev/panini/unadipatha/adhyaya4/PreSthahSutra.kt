package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.9 प्रे स्थः: प्रस्थायिन्. */
object PreSthahSutra : UnadiShabdaSutra(
    number = "4.9", text = "प्रे स्थः", pratyaya = "इनि", surface = "इन्",
    itMarkers = setOf(ItMarker.NIT),
    note = "प्र उपपद रहते।",
    words = listOf(
        UnadiWord("01.1077", "स्था", "प्रस्थायिन्", "प्रस्थान करने वाला", setOf(Linga.PUMS), before = "प्र"),
    ),
)
