package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.41 वृश्चिकृष्योः किकन्: वृश्चिक, कृषिक. */
object VrshcikrshyohKikanSutra : UnadiShabdaSutra(
    number = "2.41", text = "वृश्चिकृष्योः किकन्", pratyaya = "किकन्", surface = "इक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("06.0012", "व्रस्च्", "वृश्चिक", "बिच्छू", setOf(Linga.PUMS), stem = "वृश्च्"),
        UnadiWord("01.1145", "कृष्", "कृषिक", "किसान", setOf(Linga.PUMS)),
    ),
)
