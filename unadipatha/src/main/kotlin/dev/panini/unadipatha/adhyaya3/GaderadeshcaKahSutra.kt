package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.106 गडेरादेश्च कः: कडत्र, कलत्र. */
object GaderadeshcaKahSutra : UnadiShabdaSutra(
    number = "3.106", text = "गडेरादेश्च कः", pratyaya = "अत्रन्", surface = "अत्र",
    itMarkers = setOf(ItMarker.N),
    note = "आदि ग् को क् होता है।",
    words = listOf(
        UnadiWord("01.0886", "गड्", "कडत्र", "पत्नी", setOf(Linga.NAPUMSAKA), stem = "कड्"),
        UnadiWord("01.0886", "गड्", "कलत्र", "पत्नी", setOf(Linga.NAPUMSAKA), stem = "कल्"),
    ),
)
