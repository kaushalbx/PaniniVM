package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.137 आङि श्रिहनिभ्यां ह्रस्वश्च: अश्रि, अहि. */
object AniShrihanibhyamHrasvashcaSutra : UnadiShabdaSutra(
    number = "4.137", text = "आङि श्रिहनिभ्यां ह्रस्वश्च", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT, ItMarker.DIT),
    note = "आङ् उपपद रहते; आ को ह्रस्व होता है।",
    words = listOf(
        UnadiWord("01.1044", "श्रि", "अश्रि", "किनारा, कोना", setOf(Linga.STRI), stem = "श्र्", before = "अ"),
        UnadiWord("02.0002", "हन्", "अहि", "साँप, वृत्र", setOf(Linga.PUMS), stem = "ह्", before = "अ"),
    ),
)
