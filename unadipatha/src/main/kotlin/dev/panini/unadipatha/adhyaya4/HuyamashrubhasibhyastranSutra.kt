package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.167 हुयामाश्रुभसिभ्यस्त्रन्: होत्र, यात्रा, मात्रा, श्रोत्र. */
object HuyamashrubhasibhyastranSutra : UnadiShabdaSutra(
    number = "4.167", text = "हुयामाश्रुभसिभ्यस्त्रन्", pratyaya = "त्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("03.0001", "हु", "होत्र", "हवन", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0044", "या", "यात्रा", "यात्रा", setOf(Linga.STRI)),
        UnadiWord("02.0057", "मा", "मात्रा", "परिमाण", setOf(Linga.STRI)),
        UnadiWord("01.1092", "श्रु", "श्रोत्र", "कान", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0019", "भस्", "भस्त्रा", "धौंकनी", setOf(Linga.STRI)),
    ),
)
