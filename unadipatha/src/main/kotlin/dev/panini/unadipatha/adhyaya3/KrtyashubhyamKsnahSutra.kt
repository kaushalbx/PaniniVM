package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.17 कृत्यशूभ्यां क्स्नः: कृत्स्न, अक्ष्ण. */
object KrtyashubhyamKsnahSutra : UnadiShabdaSutra(
    number = "3.17", text = "कृत्यशूभ्यां क्स्नः", pratyaya = "क्स्न", surface = "स्न",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("06.0171", "कृत्", "कृत्स्न", "सम्पूर्ण", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("05.0020", "अश्", "अक्ष्ण", "अखण्ड", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
