package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.206 स्कन्देश्च स्वाङ्गे: स्कन्धस्. */
object SkandeshcaSvangeSutra : UnadiShabdaSutra(
    number = "4.206", text = "स्कन्देश्च स्वाङ्गे", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "अंग अर्थ में, अन्त्य को ध् आदेश होता है।",
    words = listOf(
        UnadiWord("01.1134", "स्कन्द्", "स्कन्धस्", "कन्धा", setOf(Linga.NAPUMSAKA), stem = "स्कन्ध्"),
    ),
)
