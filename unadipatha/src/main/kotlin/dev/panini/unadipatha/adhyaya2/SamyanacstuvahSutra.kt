package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.89 सम्यानच्स्तुवः: संस्तवान. */
object SamyanacstuvahSutra : UnadiShabdaSutra(
    number = "2.89", text = "सम्यानच्स्तुवः", pratyaya = "आनच्", surface = "आन",
    itMarkers = setOf(ItMarker.CIT),
    note = "सम् उपपद रहते।",
    words = listOf(
        UnadiWord("02.0038", "स्तु", "संस्तवान", "वक्ता", setOf(Linga.PUMS), before = "सम्"),
    ),
)
