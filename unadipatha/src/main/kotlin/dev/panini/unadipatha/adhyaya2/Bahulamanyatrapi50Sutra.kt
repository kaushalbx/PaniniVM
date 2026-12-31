package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.50 बहुलमन्यत्रापि: कठिन, नलिन, मलिन, कुण्डिन. */
object Bahulamanyatrapi50Sutra : UnadiShabdaSutra(
    number = "2.50", text = "बहुलमन्यत्रापि", pratyaya = "इनच्", surface = "इन",
    itMarkers = setOf(ItMarker.CIT),
    note = "अन्य धातुओं से भी बहुल होता है।",
    words = listOf(
        UnadiWord("01.0385", "कठ्", "कठिन", "कड़ा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0972", "नल्", "नलिन", "कमल", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0566", "मल्", "मलिन", "मैला", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0303", "कुण्ड्", "कुण्डिन", "एक नगर", setOf(Linga.NAPUMSAKA)),
        UnadiWord("04.0043", "दो", "दिन", "दिन", setOf(Linga.NAPUMSAKA), stem = "द्"),
    ),
)
