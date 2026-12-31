package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.66 वङ्क्र्यादयश्च: वङ्क्रि, वप्रि, अंह्रि, अङ्घ्रि. */
object VankryadayashcaSutra : UnadiShabdaSutra(
    number = "4.66", text = "वङ्क्र्यादयश्च", pratyaya = "क्रिन्", surface = "रि",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("01.0093", "वङ्क्", "वङ्क्रि", "पसली, एक बाजा", setOf(Linga.STRI)),
        UnadiWord("01.1158", "वप्", "वप्रि", "खेत", setOf(Linga.PUMS)),
        UnadiWord("01.0722", "अंह्", "अंह्रि", "पैर", setOf(Linga.PUMS)),
        UnadiWord("01.0115", "अङ्घ्", "अङ्घ्रि", "पैर", setOf(Linga.PUMS)),
        UnadiWord(null, "तन्द्", "तन्द्रि", "आलस्य", setOf(Linga.STRI), barred = setOf("6.4.24")),
        UnadiWord("03.0002", "भी", "भेरि", "नगाड़ा", setOf(Linga.STRI), stem = "भे"),
    ),
)
