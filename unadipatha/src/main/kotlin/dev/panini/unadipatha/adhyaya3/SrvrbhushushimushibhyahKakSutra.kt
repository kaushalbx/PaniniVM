package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.41 सृवृभूशुषिमुषिभ्यः कक्: सृक, वृक, भूक, शुष्क. */
object SrvrbhushushimushibhyahKakSutra : UnadiShabdaSutra(
    number = "3.41", text = "सृवृभूशुषिमुषिभ्यः कक्", pratyaya = "कक्", surface = "क",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.1085", "सृ", "सृक", "कमल, वायु", setOf(Linga.PUMS)),
        UnadiWord("05.0008", "वृ", "वृक", "भेड़िया", setOf(Linga.PUMS)),
        UnadiWord("01.0001", "भू", "भूक", "छेद", setOf(Linga.NAPUMSAKA)),
        UnadiWord("04.0080", "शुष्", "शुष्क", "सूखा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("09.0066", "मुष्", "मुष्क", "अण्डकोश", setOf(Linga.PUMS)),
    ),
)
