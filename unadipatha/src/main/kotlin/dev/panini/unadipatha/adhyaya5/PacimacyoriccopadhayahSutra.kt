package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.37 पचिमच्योरिच्चोपधायाः: पेचक, मेचक. */
object PacimacyoriccopadhayahSutra : UnadiShabdaSutra(
    number = "5.37", text = "पचिमच्योरिच्चोपधायाः", pratyaya = "वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.N),
    note = "उपधा को इ होता है।",
    words = listOf(
        UnadiWord("01.1151", "पच्", "पेचक", "उल्लू", setOf(Linga.PUMS), stem = "पिच्"),
        UnadiWord("01.0195", "मच्", "मेचक", "काला", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "मिच्"),
    ),
)
