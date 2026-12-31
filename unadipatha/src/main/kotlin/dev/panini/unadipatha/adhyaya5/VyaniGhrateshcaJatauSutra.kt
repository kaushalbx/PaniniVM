package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.63 व्याङि घ्रातेश्च जातौ: व्याघ्र. */
object VyaniGhrateshcaJatauSutra : UnadiShabdaSutra(
    number = "5.63", text = "व्याङि घ्रातेश्च जातौ", pratyaya = "क", surface = "अ",
    itMarkers = setOf(ItMarker.KIT),
    note = "वि और आङ् उपपद रहते, जाति अर्थ में।",
    words = listOf(
        UnadiWord("01.1075", "घ्रा", "व्याघ्र", "बाघ", setOf(Linga.PUMS), stem = "घ्र्", before = "व्या"),
    ),
)
