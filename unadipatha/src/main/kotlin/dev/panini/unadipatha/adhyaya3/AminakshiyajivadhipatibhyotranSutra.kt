package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.105 अमिनक्षियजिवधिपतिभ्योऽत्रन्: अमत्र, नक्षत्र, यजत्र, वधत्र. */
object AminakshiyajivadhipatibhyotranSutra : UnadiShabdaSutra(
    number = "3.105", text = "अमिनक्षियजिवधिपतिभ्योऽत्रन्", pratyaya = "अत्रन्", surface = "अत्र",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.0536", "अम्", "अमत्र", "पात्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0752", "नक्ष्", "नक्षत्र", "तारा", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1157", "यज्", "यजत्र", "पूज्य", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("02.0002", "हन्", "वधत्र", "आयुध", setOf(Linga.NAPUMSAKA), stem = "वध्"),
        UnadiWord("01.0979", "पत्", "पतत्र", "पंख", setOf(Linga.NAPUMSAKA)),
    ),
)
