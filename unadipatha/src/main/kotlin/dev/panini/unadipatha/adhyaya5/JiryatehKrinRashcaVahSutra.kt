package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.49 जीर्यतेः क्रिन् रश्च वः: जिव्रि. */
object JiryatehKrinRashcaVahSutra : UnadiShabdaSutra(
    number = "5.49", text = "जीर्यतेः क्रिन् रश्च वः", pratyaya = "क्रिन्", surface = "रि",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "र् को व् होता है और दीर्घ नहीं होता।",
    words = listOf(
        UnadiWord("04.0025", "जॄ", "जिव्रि", "काल, पक्षी", setOf(Linga.PUMS), stem = "जिव्", barred = setOf("8.2.77")),
    ),
)
