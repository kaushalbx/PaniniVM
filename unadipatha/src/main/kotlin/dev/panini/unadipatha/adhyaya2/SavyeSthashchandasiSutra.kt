package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.101 सव्ये स्थश्छन्दसि: सव्येष्ठृ. */
object SavyeSthashchandasiSutra : UnadiShabdaSutra(
    number = "2.101", text = "सव्ये स्थश्छन्दसि", pratyaya = "ऋ", surface = "ऋ",
    itMarkers = setOf(ItMarker.DIT),
    note = "सव्य उपपद रहते, वेद में; सप्तमी का लुक् नहीं होता और षत्व होता है।",
    words = listOf(
        UnadiWord("01.1077", "स्था", "सव्येष्ठृ", "सारथि", setOf(Linga.PUMS), stem = "ष्ठ्", before = "सव्ये"),
    ),
)
