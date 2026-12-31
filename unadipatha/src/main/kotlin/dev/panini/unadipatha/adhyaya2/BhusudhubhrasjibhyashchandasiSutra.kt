package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.81 भूसूधूभ्रस्जिभ्यश्छन्दसि: भुवन, सुवन, निधुवन, भृज्जन. */
object BhusudhubhrasjibhyashchandasiSutra : UnadiShabdaSutra(
    number = "2.81", text = "भूसूधूभ्रस्जिभ्यश्छन्दसि", pratyaya = "क्युन्", surface = "अन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "वेद में।",
    words = listOf(
        UnadiWord("01.0001", "भू", "भुवन", "लोक", setOf(Linga.NAPUMSAKA), stem = "भुव्"),
        UnadiWord("02.0025", "सू", "सुवन", "सूर्य", setOf(Linga.PUMS), stem = "सुव्"),
        UnadiWord("05.0010", "धू", "निधुवन", "सुरत", setOf(Linga.NAPUMSAKA), stem = "धुव्", before = "नि"),
        UnadiWord("06.0004", "भ्रस्ज्", "भृज्जन", "भाड़", setOf(Linga.NAPUMSAKA), stem = "भृज्ज्"),
    ),
)
