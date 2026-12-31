package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.91 हुर्छेः सनो लुक् छलोपश्च: जुहुराण. */
object HurchehSanoLukChalopashcaSutra : UnadiShabdaSutra(
    number = "2.91", text = "हुर्छेः सनो लुक् छलोपश्च", pratyaya = "आनच्", surface = "आन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    note = "सन् का लुक् और छ् का लोप होता है।",
    words = listOf(
        UnadiWord("01.0239", "हुर्छ्", "जुहुराण", "चन्द्रमा", setOf(Linga.PUMS), stem = "जुहुर्"),
    ),
)
