package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.158 सर्वधातुभ्यः ष्ट्रन्: वस्त्र, अस्त्र, शस्त्र, छत्त्र. */
object SarvadhatubhyahShtranSutra : UnadiShabdaSutra(
    number = "4.158", text = "सर्वधातुभ्यः ष्ट्रन्", pratyaya = "ष्ट्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.SH, ItMarker.N),
    note = "छद् को ह्रस्व ६.४.९७ से होता है।",
    words = listOf(
        UnadiWord("02.0013", "वस्", "वस्त्र", "वस्त्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("04.0106", "अस्", "अस्त्र", "अस्त्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0828", "शस्", "शस्त्र", "शस्त्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("10.0370", "छद्", "छत्त्र", "छाता", setOf(Linga.NAPUMSAKA)),
    ),
)
