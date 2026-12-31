package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.185 रुचिवचिकुचिकुटिभ्यः कितच्: रुचित, उचित, कुचित, कुटित. */
object RucivacikucikutibhyahKitacSutra : UnadiShabdaSutra(
    number = "4.185", text = "रुचिवचिकुचिकुटिभ्यः कितच्", pratyaya = "कितच्", surface = "इत",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("01.0847", "रुच्", "रुचित", "इष्ट", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("02.0058", "वच्", "उचित", "योग्य", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "उच्"),
        UnadiWord("06.0095", "कुच्", "कुचित", "परिमित", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("06.0093", "कुट्", "कुटित", "टेढ़ा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
