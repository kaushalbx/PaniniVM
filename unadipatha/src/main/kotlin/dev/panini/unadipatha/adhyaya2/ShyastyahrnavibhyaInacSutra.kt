package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.47 श्यास्त्याहृञविभ्य इनच्: श्येन, स्त्येन, हरिण, अविन. */
object ShyastyahrnavibhyaInacSutra : UnadiShabdaSutra(
    number = "2.47", text = "श्यास्त्याहृञविभ्य इनच्", pratyaya = "इनच्", surface = "इन",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("01.1118", "श्यै", "श्येन", "बाज", setOf(Linga.PUMS), stem = "श्या"),
        UnadiWord("01.1058", "स्त्यै", "स्त्येन", "चोर", setOf(Linga.PUMS), stem = "स्त्या"),
        UnadiWord("01.1046", "हृ", "हरिण", "हिरन", setOf(Linga.PUMS)),
        UnadiWord("01.0684", "अव्", "अविन", "अध्वर्यु", setOf(Linga.PUMS)),
    ),
)
