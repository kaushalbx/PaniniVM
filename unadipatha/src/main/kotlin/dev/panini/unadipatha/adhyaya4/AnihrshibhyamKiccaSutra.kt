package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.17 अनिहृषिभ्याम् किच्च: अनीक, हृषीक. */
object AnihrshibhyamKiccaSutra : UnadiShabdaSutra(
    number = "4.17", text = "अनिहृषिभ्याम् किच्च", pratyaya = "ईकन्", surface = "ईक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("02.0065", "अन्", "अनीक", "सेना", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("04.0142", "हृष्", "हृषीक", "इन्द्रिय", setOf(Linga.NAPUMSAKA)),
    ),
)
