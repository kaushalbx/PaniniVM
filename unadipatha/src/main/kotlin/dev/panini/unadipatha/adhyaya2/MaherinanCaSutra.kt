package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.57 महेरिनण् च: माहिन, महिन. */
object MaherinanCaSutra : UnadiShabdaSutra(
    number = "2.57", text = "महेरिनण् च", pratyaya = "इनण्", surface = "इन",
    itMarkers = setOf(ItMarker.NIT),
    note = "इनन् भी होता है।",
    words = listOf(
        UnadiWord("01.0831", "मह्", "माहिन", "राज्य", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0831", "मह्", "महिन", "राज्य", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("इनन्", "इन", setOf(ItMarker.N))),
    ),
)
