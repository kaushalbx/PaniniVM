package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.215 अञ्च्यञ्जियुजिभृजिभ्यः कुञ्च: अङ्कस्, अङ्गस्, योगस्, भर्गस्. */
object AncyanjiyujibhrjibhyahKuncaSutra : UnadiShabdaSutra(
    number = "4.215", text = "अञ्च्यञ्जियुजिभृजिभ्यः कुञ्च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "अन्त्य को कवर्ग आदेश होता है।",
    words = listOf(
        UnadiWord("01.0215", "अञ्च्", "अङ्कस्", "चिह्न, शरीर", setOf(Linga.NAPUMSAKA), stem = "अङ्क्"),
        UnadiWord("07.0021", "अञ्ज्", "अङ्गस्", "पक्षी", setOf(Linga.NAPUMSAKA), stem = "अङ्ग्"),
        UnadiWord("07.0007", "युज्", "योगस्", "समाधि", setOf(Linga.NAPUMSAKA), stem = "युग्"),
        UnadiWord("01.0202", "भृज्", "भर्गस्", "तेज", setOf(Linga.NAPUMSAKA), stem = "भृग्"),
    ),
)
