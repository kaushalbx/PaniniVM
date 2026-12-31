package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.111 पृषिरञ्जिभ्यां कित्: पृषत, रजत. */
object PrshiranjibhyamKitSutra : UnadiShabdaSutra(
    number = "3.111", text = "पृषिरञ्जिभ्यां कित्", pratyaya = "अतच्", surface = "अत",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("01.0802", "पृष्", "पृषत", "मृग, बूँद", setOf(Linga.PUMS)),
        UnadiWord("01.1154", "रञ्ज्", "रजत", "चाँदी", setOf(Linga.NAPUMSAKA), stem = "रज्"),
    ),
)
