package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.65 अदिशदिभूशुभिभ्यः क्रिन्: अद्रि, शद्रि, भूरि, शुभ्रि. */
object AdishadibhushubhibhyahKrinSutra : UnadiShabdaSutra(
    number = "4.65", text = "अदिशदिभूशुभिभ्यः क्रिन्", pratyaya = "क्रिन्", surface = "रि",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("02.0001", "अद्", "अद्रि", "पर्वत", setOf(Linga.PUMS)),
        UnadiWord("01.0991", "शद्", "शद्रि", "बादल, हाथी", setOf(Linga.PUMS)),
        UnadiWord("01.0001", "भू", "भूरि", "प्रचुर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0500", "शुभ्", "शुभ्रि", "ब्रह्मा", setOf(Linga.PUMS)),
    ),
)
