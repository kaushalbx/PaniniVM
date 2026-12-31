package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.20 पर्फरीकादयश्च: पर्फरीक, दर्दरीक, झर्झरीक, चञ्चरीक. */
object ParpharikadayashcaSutra : UnadiShabdaSutra(
    number = "4.20", text = "पर्फरीकादयश्च", pratyaya = "ईकन्", surface = "ईक",
    itMarkers = setOf(ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("06.0121", "स्फुर्", "पर्फरीक", "कोंपल", setOf(Linga.NAPUMSAKA), stem = "पर्फर्"),
        UnadiWord("09.0026", "दॄ", "दर्दरीक", "एक बाजा", setOf(Linga.NAPUMSAKA), stem = "दर्दर्"),
        UnadiWord("01.0815", "झर्झ्", "झर्झरीक", "शरीर", setOf(Linga.NAPUMSAKA), stem = "झर्झर्"),
        UnadiWord("01.0640", "चर्", "चञ्चरीक", "भौंरा", setOf(Linga.PUMS), stem = "चञ्चर्"),
        UnadiWord("06.0139", "मृ", "मर्मरीक", "हीन जन", setOf(Linga.PUMS), stem = "मर्मर्"),
        UnadiWord("06.0145", "कॄ", "कर्करीका", "झारी", setOf(Linga.STRI), stem = "कर्कर्"),
        UnadiWord("06.0059", "पुण्", "पुण्डरीक", "श्वेत कमल", setOf(Linga.NAPUMSAKA), stem = "पुण्डर्"),
        UnadiWord("06.0059", "पुण्", "पुण्डरीक", "बाघ, अग्नि, दिग्गज", setOf(Linga.PUMS), stem = "पुण्डर्"),
    ),
)
