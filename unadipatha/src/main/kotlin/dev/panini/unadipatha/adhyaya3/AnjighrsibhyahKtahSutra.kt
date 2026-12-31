package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.89 अञ्जिघृसिभ्यः क्तः: अक्त, घृत, सित. */
object AnjighrsibhyahKtahSutra : UnadiShabdaSutra(
    number = "3.89", text = "अञ्जिघृसिभ्यः क्तः", pratyaya = "क्त", surface = "त",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("07.0021", "अञ्ज्", "अक्त", "अंजन", setOf(Linga.NAPUMSAKA), stem = "अज्"),
        UnadiWord("01.1088", "घृ", "घृत", "घी", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0002", "सि", "सित", "सफेद", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
