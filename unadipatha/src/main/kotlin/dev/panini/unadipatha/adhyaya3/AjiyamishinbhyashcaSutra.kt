package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.61 अजियमिशीङ्भ्यश्च: वयुन, यमुना, शयुन. */
object AjiyamishinbhyashcaSutra : UnadiShabdaSutra(
    number = "3.61", text = "अजियमिशीङ्भ्यश्च", pratyaya = "उनन्", surface = "उन",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("01.0262", "अज्", "वयुन", "ज्ञान, देवमन्दिर", setOf(Linga.NAPUMSAKA), stem = "वी"),
        UnadiWord("01.1139", "यम्", "यमुना", "यमुना", setOf(Linga.STRI)),
        UnadiWord("02.0026", "शी", "शयुन", "अजगर", setOf(Linga.PUMS)),
    ),
)
