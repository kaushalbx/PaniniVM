package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.121 बहुलमन्यत्रापि: आचक्षुस्, परिचक्षुस्. */
object Bahulamanyatrapi121Sutra : UnadiShabdaSutra(
    number = "2.121", text = "बहुलमन्यत्रापि", pratyaya = "उसि", surface = "उस्",
    itMarkers = setOf(ItMarker.N),
    note = "अन्य धातुओं से भी बहुल होता है।",
    words = listOf(
        UnadiWord("02.0007", "चक्ष्", "आचक्षुस्", "विद्वान्", setOf(Linga.PUMS), before = "आ"),
        UnadiWord("02.0007", "चक्ष्", "परिचक्षुस्", "देखने वाला", setOf(Linga.PUMS), before = "परि"),
    ),
)
