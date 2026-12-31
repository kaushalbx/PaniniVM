package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.110 द्युतेरिसिन्नादेश्च जः: ज्योतिस्. */
object DyuterisinnadeshcaJahSutra : UnadiShabdaSutra(
    number = "2.110", text = "द्युतेरिसिन्नादेश्च जः", pratyaya = "इसिन्", surface = "इस्",
    itMarkers = setOf(ItMarker.N),
    note = "आदि द् को ज् होता है।",
    words = listOf(
        UnadiWord("01.0842", "द्युत्", "ज्योतिस्", "प्रकाश", setOf(Linga.NAPUMSAKA), stem = "ज्युत्"),
    ),
)
