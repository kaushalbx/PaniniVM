package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.14 चकिरम्योरुच्चोपधायाः: चुक्र, रुम्र. */
object CakiramyoruccopadhayahSutra : UnadiShabdaSutra(
    number = "2.14", text = "चकिरम्योरुच्चोपधायाः", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "उपधा को उ आदेश होता है।",
    words = listOf(
        UnadiWord("01.0098", "चक्", "चुक्र", "खट्टा पदार्थ", setOf(Linga.NAPUMSAKA), stem = "चुक्"),
        UnadiWord("01.0953", "रम्", "रुम्र", "अरुण", setOf(Linga.PUMS), stem = "रुम्"),
    ),
)
