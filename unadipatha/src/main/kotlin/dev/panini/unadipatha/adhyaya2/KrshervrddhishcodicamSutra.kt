package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.39 कृषेर्वृद्धिश्चोदीचाम्: कार्षक, कृषक. */
object KrshervrddhishcodicamSutra : UnadiShabdaSutra(
    number = "2.39", text = "कृषेर्वृद्धिश्चोदीचाम्", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "उदीच्य आचार्यों के मत में वृद्धि होती है।",
    words = listOf(
        UnadiWord("01.1145", "कृष्", "कार्षक", "किसान", setOf(Linga.PUMS), stem = "कार्ष्"),
        UnadiWord("01.1145", "कृष्", "कृषक", "किसान", setOf(Linga.PUMS)),
    ),
)
