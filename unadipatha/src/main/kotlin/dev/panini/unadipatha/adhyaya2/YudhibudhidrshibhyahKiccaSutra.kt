package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.90 युधिबुधिदृशिभ्यः किच्च: युधान, बुधान, दृशान. */
object YudhibudhidrshibhyahKiccaSutra : UnadiShabdaSutra(
    number = "2.90", text = "युधिबुधिदृशिभ्यः किच्च", pratyaya = "आनच्", surface = "आन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("04.0069", "युध्", "युधान", "योद्धा", setOf(Linga.PUMS)),
        UnadiWord("04.0068", "बुध्", "बुधान", "आचार्य", setOf(Linga.PUMS)),
        UnadiWord("01.1143", "दृश्", "दृशान", "लोकपाल", setOf(Linga.PUMS)),
    ),
)
