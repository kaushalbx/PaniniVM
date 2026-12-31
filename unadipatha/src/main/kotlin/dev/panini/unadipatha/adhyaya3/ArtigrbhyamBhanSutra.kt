package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.152 अर्तिगॄभ्यां भन्: अर्भ, गर्भ. */
object ArtigrbhyamBhanSutra : UnadiShabdaSutra(
    number = "3.152", text = "अर्तिगॄभ्यां भन्", pratyaya = "भन्", surface = "भ",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.1086", "ऋ", "अर्भ", "बालक", setOf(Linga.PUMS)),
        UnadiWord("06.0146", "गॄ", "गर्भ", "गर्भ", setOf(Linga.PUMS)),
    ),
)
