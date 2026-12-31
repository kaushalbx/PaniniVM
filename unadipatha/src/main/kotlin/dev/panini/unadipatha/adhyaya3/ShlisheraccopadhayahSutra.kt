package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.19 श्लिषेरच्चोपधायाः: श्लक्ष्ण. */
object ShlisheraccopadhayahSutra : UnadiShabdaSutra(
    number = "3.19", text = "श्लिषेरच्चोपधायाः", pratyaya = "क्स्न", surface = "स्न",
    itMarkers = setOf(ItMarker.KIT),
    note = "उपधा को अकार होता है।",
    words = listOf(
        UnadiWord("04.0083", "श्लिष्", "श्लक्ष्ण", "चिकना", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "श्लष्"),
    ),
)
