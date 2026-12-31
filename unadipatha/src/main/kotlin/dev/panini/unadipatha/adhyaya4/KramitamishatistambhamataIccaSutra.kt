package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.121 क्रमितमिशतिस्तम्भामत इच्च: क्रिमि, कृमि, तिमि, शिति. */
object KramitamishatistambhamataIccaSutra : UnadiShabdaSutra(
    number = "4.121", text = "क्रमितमिशतिस्तम्भामत इच्च", pratyaya = "इन्", surface = "इ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु के अकार को इ होता है।",
    words = listOf(
        UnadiWord("01.0545", "क्रम्", "क्रिमि", "कीड़ा", setOf(Linga.PUMS), stem = "क्रिम्"),
        UnadiWord("01.0545", "क्रम्", "कृमि", "कीड़ा", setOf(Linga.PUMS), stem = "कृम्"),
        UnadiWord("04.0099", "तम्", "तिमि", "एक बड़ी मछली", setOf(Linga.PUMS), stem = "तिम्"),
        UnadiWord(null, "शत्", "शिति", "काला, श्वेत", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "शित्"),
        UnadiWord("01.0451", "स्तम्भ्", "स्तिम्भि", "समुद्र", setOf(Linga.PUMS), stem = "स्तिम्भ्"),
    ),
)
