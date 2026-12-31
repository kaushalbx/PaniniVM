package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.111 वसौ रुचेः संज्ञायाम्: वसुरोचिस्. */
object VasauRucehSamjnayamSutra : UnadiShabdaSutra(
    number = "2.111", text = "वसौ रुचेः संज्ञायाम्", pratyaya = "इसिन्", surface = "इस्",
    itMarkers = setOf(ItMarker.N),
    note = "वसु उपपद रहते, संज्ञा में।",
    words = listOf(
        UnadiWord("01.0847", "रुच्", "वसुरोचिस्", "यज्ञ", setOf(Linga.PUMS), before = "वसु"),
    ),
)
