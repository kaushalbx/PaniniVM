package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.10 कॄवॄजॄसिद्रुपन्यनिस्वपिभ्यो नित्: कर्ण, वर्ण, जर्ण, सेना. */
object KrvrjrsidrupanyanisvapibhyoNitSutra : UnadiShabdaSutra(
    number = "3.10", text = "कॄवॄजॄसिद्रुपन्यनिस्वपिभ्यो नित्", pratyaya = "न", surface = "न",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "कर्ण", "कान", setOf(Linga.PUMS)),
        UnadiWord("09.0019", "वॄ", "वर्ण", "रंग", setOf(Linga.PUMS)),
        UnadiWord("04.0025", "जॄ", "जर्ण", "चन्द्र, वृक्ष", setOf(Linga.PUMS)),
        UnadiWord("05.0002", "सि", "सेना", "सेना", setOf(Linga.STRI)),
        UnadiWord("01.1095", "द्रु", "द्रोण", "द्रोण", setOf(Linga.PUMS)),
        UnadiWord("01.0508", "पन्", "पन्न", "नीची गति वाला", setOf(Linga.PUMS)),
        UnadiWord("02.0065", "अन्", "अन्न", "भोजन", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0063", "स्वप्", "स्वप्न", "नींद", setOf(Linga.PUMS)),
    ),
)
