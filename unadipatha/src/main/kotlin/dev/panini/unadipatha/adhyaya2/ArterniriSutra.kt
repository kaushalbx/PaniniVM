package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.8 अर्तेर्निरि: निर्ऋथ. */
object ArterniriSutra : UnadiShabdaSutra(
    number = "2.8", text = "अर्तेर्निरि", pratyaya = "थक्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT),
    note = "निर् उपपद रहते।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "निर्ऋथ", "एक साम", setOf(Linga.NAPUMSAKA), before = "निर्"),
    ),
)
