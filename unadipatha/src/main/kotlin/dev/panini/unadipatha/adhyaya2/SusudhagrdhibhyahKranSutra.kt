package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.25 सुसूधागृधिभ्यः क्रन्: सुर, सूर, धीर, गृध्र. */
object SusudhagrdhibhyahKranSutra : UnadiShabdaSutra(
    number = "2.25", text = "सुसूधागृधिभ्यः क्रन्", pratyaya = "क्रन्", surface = "र",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("05.0001", "सु", "सुर", "देव", setOf(Linga.PUMS)),
        UnadiWord("02.0025", "सू", "सूर", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("03.0011", "धा", "धीर", "धैर्यवान्", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "धी"),
        UnadiWord("04.0161", "गृध्", "गृध्र", "गीध", setOf(Linga.PUMS)),
    ),
)
