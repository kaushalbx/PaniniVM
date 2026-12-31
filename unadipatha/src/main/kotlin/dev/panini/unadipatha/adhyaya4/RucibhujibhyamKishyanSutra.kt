package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.178 रुचिभुजिभ्यां किष्यन्: रुचिष्य, भुजिष्य. */
object RucibhujibhyamKishyanSutra : UnadiShabdaSutra(
    number = "4.178", text = "रुचिभुजिभ्यां किष्यन्", pratyaya = "किष्यन्", surface = "इष्य",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.0847", "रुच्", "रुचिष्य", "इष्ट", setOf(Linga.NAPUMSAKA)),
        UnadiWord("07.0017", "भुज्", "भुजिष्य", "दास", setOf(Linga.PUMS)),
    ),
)
