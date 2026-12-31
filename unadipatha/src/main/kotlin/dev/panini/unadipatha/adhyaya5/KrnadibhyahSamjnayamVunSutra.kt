package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.35 कृञादिभ्यः संज्ञायाम् वुन्: करक, करका, कटक, नरक. */
object KrnadibhyahSamjnayamVunSutra : UnadiShabdaSutra(
    number = "5.35", text = "कृञादिभ्यः संज्ञायाम् वुन्", pratyaya = "वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.N),
    note = "संज्ञा में।",
    words = listOf(
        UnadiWord("08.0010", "कृ", "करक", "कमण्डलु", setOf(Linga.PUMS)),
        UnadiWord("08.0010", "कृ", "करका", "ओला", setOf(Linga.STRI)),
        UnadiWord("01.0331", "कट्", "कटक", "कंगन", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("09.0030", "नॄ", "नरक", "नरक", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("01.1085", "सृ", "सरक", "आकाश", setOf(Linga.NAPUMSAKA)),
        UnadiWord("06.0067", "कुर्", "कोरक", "कली", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "कोर्"),
    ),
)
