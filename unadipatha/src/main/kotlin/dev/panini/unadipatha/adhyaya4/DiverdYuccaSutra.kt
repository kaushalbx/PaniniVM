package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.160 दिवेर्द् युच्च: द्यौत्र. */
object DiverdYuccaSutra : UnadiShabdaSutra(
    number = "4.160", text = "दिवेर्द् युच्च", pratyaya = "ष्ट्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.SH, ItMarker.N),
    note = "दिव् को द्यु आदेश और वृद्धि होती है।",
    words = listOf(
        UnadiWord("04.0001", "दिव्", "द्यौत्र", "प्रकाश", setOf(Linga.NAPUMSAKA), stem = "द्यौ"),
    ),
)
