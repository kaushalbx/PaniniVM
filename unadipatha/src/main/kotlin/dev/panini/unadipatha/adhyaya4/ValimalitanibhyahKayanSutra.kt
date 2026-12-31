package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.99 वलिमलितनिभ्यः कयन्: वलय, मलय, तनय. */
object ValimalitanibhyahKayanSutra : UnadiShabdaSutra(
    number = "4.99", text = "वलिमलितनिभ्यः कयन्", pratyaya = "कयन्", surface = "अय",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.0564", "वल्", "वलय", "कंगन", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("01.0566", "मल्", "मलय", "एक पर्वत", setOf(Linga.PUMS)),
        UnadiWord("08.0001", "तन्", "तनय", "पुत्र", setOf(Linga.PUMS)),
    ),
)
