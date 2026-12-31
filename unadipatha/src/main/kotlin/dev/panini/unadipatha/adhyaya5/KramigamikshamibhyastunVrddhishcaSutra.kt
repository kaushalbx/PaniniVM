package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.43 क्रमिगमिक्षमिभ्यस्तुन् वृद्धिश्च: क्रान्तु, गान्तु, क्षान्तु. */
object KramigamikshamibhyastunVrddhishcaSutra : UnadiShabdaSutra(
    number = "5.43", text = "क्रमिगमिक्षमिभ्यस्तुन् वृद्धिश्च", pratyaya = "तुन्", surface = "तु",
    itMarkers = setOf(ItMarker.N),
    note = "धातु को वृद्धि होती है।",
    words = listOf(
        UnadiWord("01.0545", "क्रम्", "क्रान्तु", "पक्षी", setOf(Linga.PUMS), stem = "क्राम्"),
        UnadiWord("01.1137", "गम्", "गान्तु", "पथिक", setOf(Linga.PUMS), stem = "गाम्"),
        UnadiWord("01.0510", "क्षम्", "क्षान्तु", "मच्छर", setOf(Linga.PUMS), stem = "क्षाम्"),
    ),
)
