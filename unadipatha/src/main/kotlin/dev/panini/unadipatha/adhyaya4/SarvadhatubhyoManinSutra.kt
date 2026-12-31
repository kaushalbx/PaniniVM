package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.144 सर्वधातुभ्यो मनिन्: कर्मन्, चर्मन्, भस्मन्, जन्मन्. */
object SarvadhatubhyoManinSutra : UnadiShabdaSutra(
    number = "4.144", text = "सर्वधातुभ्यो मनिन्", pratyaya = "मनिन्", surface = "मन्",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("08.0010", "कृ", "कर्मन्", "कर्म", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0640", "चर्", "चर्मन्", "चमड़ा", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0019", "भस्", "भस्मन्", "राख", setOf(Linga.NAPUMSAKA)),
        UnadiWord("04.0044", "जन्", "जन्मन्", "जन्म", setOf(Linga.NAPUMSAKA)),
        UnadiWord("09.0015", "शॄ", "शर्मन्", "सुख", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1077", "स्था", "स्थामन्", "बल", setOf(Linga.NAPUMSAKA)),
        UnadiWord("10.0370", "छद्", "छद्मन्", "कपट", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1120", "त्रै", "सुत्रामन्", "इन्द्र", setOf(Linga.PUMS), stem = "त्रा", before = "सु"),
    ),
)
