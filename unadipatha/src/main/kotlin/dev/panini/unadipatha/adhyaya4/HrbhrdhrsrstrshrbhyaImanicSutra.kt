package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.147 हृभृधृसृस्तृशॄभ्य इमनिच्: हरिमन्, भरिमन्, धरिमन्, सरिमन्. */
object HrbhrdhrsrstrshrbhyaImanicSutra : UnadiShabdaSutra(
    number = "4.147", text = "हृभृधृसृस्तृशॄभ्य इमनिच्", pratyaya = "इमनिच्", surface = "इमन्",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("01.1046", "हृ", "हरिमन्", "काल", setOf(Linga.PUMS)),
        UnadiWord("01.1045", "भृ", "भरिमन्", "कुटुम्ब", setOf(Linga.PUMS)),
        UnadiWord("01.1047", "धृ", "धरिमन्", "रूप", setOf(Linga.PUMS)),
        UnadiWord("01.1085", "सृ", "सरिमन्", "वायु", setOf(Linga.PUMS)),
        UnadiWord("09.0017", "स्तॄ", "स्तरिमन्", "शय्या", setOf(Linga.PUMS)),
        UnadiWord("09.0015", "शॄ", "शरिमन्", "प्रसव", setOf(Linga.PUMS)),
    ),
)
