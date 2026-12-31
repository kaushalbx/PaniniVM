package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.108 मूशक्यबिभ्यः क्लः: मूल, शक्ल, अम्ब्ल, अम्ल. */
object MushakyabibhyahKlahSutra : UnadiShabdaSutra(
    number = "4.108", text = "मूशक्यबिभ्यः क्लः", pratyaya = "क्ल", surface = "ल",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.1122", "मू", "मूल", "जड़", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0017", "शक्", "शक्ल", "प्रिय बोलने वाला", setOf(Linga.PUMS)),
        UnadiWord("01.0438", "अम्ब्", "अम्ब्ल", "खट्टा रस", setOf(Linga.PUMS)),
        UnadiWord("01.0536", "अम्", "अम्ल", "खट्टा रस", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
