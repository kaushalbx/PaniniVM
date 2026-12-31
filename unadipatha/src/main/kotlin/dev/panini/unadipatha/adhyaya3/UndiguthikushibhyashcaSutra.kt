package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.68 उन्दिगुथिकुषिभ्यश्च: उत्स, गुत्स, कुक्ष. */
object UndiguthikushibhyashcaSutra : UnadiShabdaSutra(
    number = "3.68", text = "उन्दिगुथिकुषिभ्यश्च", pratyaya = "स", surface = "स",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("07.0020", "उन्द्", "उत्स", "झरना", setOf(Linga.PUMS), stem = "उद्"),
        UnadiWord(null, "गुथ्", "गुत्स", "गुच्छा", setOf(Linga.PUMS)),
        UnadiWord("09.0054", "कुष्", "कुक्ष", "पेट", setOf(Linga.PUMS)),
    ),
)
