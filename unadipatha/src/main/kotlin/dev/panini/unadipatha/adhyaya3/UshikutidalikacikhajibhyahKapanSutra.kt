package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.142 उषिकुटिदलिकचिखजिभ्यः कपन्: उषप, कुटप, दलप, कचप. */
object UshikutidalikacikhajibhyahKapanSutra : UnadiShabdaSutra(
    number = "3.142", text = "उषिकुटिदलिकचिखजिभ्यः कपन्", pratyaya = "कपन्", surface = "अप",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.0792", "उष्", "उषप", "अग्नि, सूर्य", setOf(Linga.PUMS)),
        UnadiWord("06.0093", "कुट्", "कुटप", "एक नाप", setOf(Linga.PUMS)),
        UnadiWord("01.0629", "दल्", "दलप", "शस्त्र", setOf(Linga.PUMS)),
        UnadiWord("01.0192", "कच्", "कचप", "साग का पत्ता", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0264", "खज्", "खजप", "घी", setOf(Linga.NAPUMSAKA)),
    ),
)
