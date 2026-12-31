package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.126 जॄविशिभ्यां झच्: जरन्त, वेशन्त. */
object JrvishibhyamJhacSutra : UnadiShabdaSutra(
    number = "3.126", text = "जॄविशिभ्यां झच्", pratyaya = "झच्", surface = "अन्त",
    itMarkers = setOf(ItMarker.CIT),
    note = "झ् को अन्त् आदेश ७.१.३ से होता है।",
    words = listOf(
        UnadiWord("04.0025", "जॄ", "जरन्त", "भैंसा", setOf(Linga.PUMS)),
        UnadiWord("06.0160", "विश्", "वेशन्त", "छोटा तालाब", setOf(Linga.PUMS)),
    ),
)
