package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.28 वृधिवपिभ्यां रन्: वर्ध्र, वप्र. */
object VrdhivapibhyamRanSutra : UnadiShabdaSutra(
    number = "2.28", text = "वृधिवपिभ्यां रन्", pratyaya = "रन्", surface = "र",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.0863", "वृध्", "वर्ध्र", "चमड़ा", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1158", "वप्", "वप्र", "परकोटा", setOf(Linga.PUMS)),
    ),
)
