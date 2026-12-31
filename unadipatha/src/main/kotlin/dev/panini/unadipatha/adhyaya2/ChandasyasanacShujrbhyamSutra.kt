package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.86 छन्दस्यसानच् शुजॄभ्याम्: शवसान, जरसान. */
object ChandasyasanacShujrbhyamSutra : UnadiShabdaSutra(
    number = "2.86", text = "छन्दस्यसानच् शुजॄभ्याम्", pratyaya = "असानच्", surface = "असान",
    itMarkers = setOf(ItMarker.CIT),
    note = "वेद में।",
    words = listOf(
        UnadiWord(null, "शु", "शवसान", "मार्ग", setOf(Linga.PUMS), stem = "शव्"),
        UnadiWord("04.0025", "जॄ", "जरसान", "पुरुष", setOf(Linga.PUMS)),
    ),
)
