package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.76 पीयुक्कणिभ्यां कालन् ह्रस्वः संप्रसारणं च: पियाल, कुणाल. */
object PiyukkanibhyamKalanHrasvahSamprasaranamCaSutra : UnadiShabdaSutra(
    number = "3.76", text = "पीयुक्कणिभ्यां कालन् ह्रस्वः संप्रसारणं च", pratyaya = "कालन्", surface = "आल",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "पीय् को ह्रस्व और क्वण् को संप्रसारण होता है।",
    words = listOf(
        UnadiWord(null, "पीय्", "पियाल", "चिरौंजी", setOf(Linga.PUMS), stem = "पिय्"),
        UnadiWord("01.0518", "क्वण्", "कुणाल", "एक देश", setOf(Linga.PUMS), stem = "कुण्"),
    ),
)
