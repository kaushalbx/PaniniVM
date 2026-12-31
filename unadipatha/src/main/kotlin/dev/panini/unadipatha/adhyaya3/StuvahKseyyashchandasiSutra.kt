package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.99 स्तुवः क्सेय्यश्छन्दसि: स्तुषेय्य. */
object StuvahKseyyashchandasiSutra : UnadiShabdaSutra(
    number = "3.99", text = "स्तुवः क्सेय्यश्छन्दसि", pratyaya = "क्सेय्य", surface = "सेय्य",
    itMarkers = setOf(ItMarker.KIT),
    note = "वेद में।",
    words = listOf(
        UnadiWord("02.0038", "स्तु", "स्तुषेय्य", "स्तुत्य", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
