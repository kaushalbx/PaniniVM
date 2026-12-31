package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.42 शलिमन्डिभ्यामूकण्: शालूक, मण्डूक. */
object ShalimandibhyamukanSutra : UnadiShabdaSutra(
    number = "4.42", text = "शलिमन्डिभ्यामूकण्", pratyaya = "ऊकण्", surface = "ऊक",
    itMarkers = setOf(ItMarker.NIT),
    words = listOf(
        UnadiWord("01.0563", "शल्", "शालूक", "कमलकन्द", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0305", "मण्ड्", "मण्डूक", "मेढक", setOf(Linga.PUMS)),
    ),
)
