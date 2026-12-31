package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.4 उषिकुषिगार्तिभ्यः स्थन्: ओष्ठ, कोष्ठ, गाथा, अर्थ. */
object UshikushigartibhyahSthanSutra : UnadiShabdaSutra(
    number = "2.4", text = "उषिकुषिगार्तिभ्यः स्थन्", pratyaya = "स्थन्", surface = "थ",
    itMarkers = setOf(ItMarker.N),
    note = "स्थन् का स् इत् की तरह हट जाता है।",
    words = listOf(
        UnadiWord("01.0792", "उष्", "ओष्ठ", "होंठ", setOf(Linga.PUMS)),
        UnadiWord("09.0054", "कुष्", "कोष्ठ", "कोठा", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0026", "गा", "गाथा", "अर्थ, गाथा", setOf(Linga.STRI)),
        UnadiWord("01.1086", "ऋ", "अर्थ", "अर्थ", setOf(Linga.PUMS)),
        UnadiWord(null, "शु", "शोथ", "सूजन", setOf(Linga.PUMS)),
    ),
)
