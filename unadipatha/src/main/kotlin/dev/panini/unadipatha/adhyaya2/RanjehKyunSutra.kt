package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.80 रञ्जेः क्युन्: रजन. */
object RanjehKyunSutra : UnadiShabdaSutra(
    number = "2.80", text = "रञ्जेः क्युन्", pratyaya = "क्युन्", surface = "अन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.1154", "रञ्ज्", "रजन", "कुसुम्भ", setOf(Linga.NAPUMSAKA), stem = "रज्"),
    ),
)
