package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.53 कॄवृदारिभ्य उनन्: करुण, करुणा, वरुण, दारुण. */
object KrvrdaribhyaUnanSutra : UnadiShabdaSutra(
    number = "3.53", text = "कॄवृदारिभ्य उनन्", pratyaya = "उनन्", surface = "उन",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "करुण", "एक वृक्ष", setOf(Linga.PUMS)),
        UnadiWord("06.0145", "कॄ", "करुणा", "दया", setOf(Linga.STRI)),
        UnadiWord("05.0008", "वृ", "वरुण", "वरुण", setOf(Linga.PUMS)),
        UnadiWord("09.0026", "दॄ", "दारुण", "भयंकर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "दार्"),
    ),
)
