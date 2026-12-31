package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.3 अवे भृञः: अवभृथ. */
object AveBhrnahSutra : UnadiShabdaSutra(
    number = "2.3", text = "अवे भृञः", pratyaya = "कथन्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "अव उपपद रहते।",
    words = listOf(
        UnadiWord("01.1045", "भृ", "अवभृथ", "यज्ञ के अन्त का स्नान", setOf(Linga.PUMS), before = "अव"),
    ),
)
