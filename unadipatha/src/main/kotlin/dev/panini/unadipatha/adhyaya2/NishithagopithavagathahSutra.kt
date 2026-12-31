package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.9 निशीथगोपीथावगथाः: निशीथ, गोपीथ, अवगथ. */
object NishithagopithavagathahSutra : UnadiShabdaSutra(
    number = "2.9", text = "निशीथगोपीथावगथाः", pratyaya = "थक्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT),
    nipatita = true,
    words = listOf(
        UnadiWord("02.0026", "शी", "निशीथ", "आधी रात", setOf(Linga.PUMS), stem = "शी", before = "नि"),
        UnadiWord("01.1074", "पा", "गोपीथ", "तीर्थ", setOf(Linga.NAPUMSAKA), stem = "पी", before = "गो"),
        UnadiWord("01.1101", "गा", "अवगथ", "प्रातः स्नान किया हुआ", setOf(Linga.PUMS), stem = "ग", before = "अव"),
    ),
)
