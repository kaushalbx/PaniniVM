package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.159 भ्रस्जिगमिनमिहनिविश्यशां वृद्धिश्च: भ्राष्ट्र, गान्त्र, नान्त्र, हान्त्र. */
object BhrasjigaminamihanivishyashamVrddhishcaSutra : UnadiShabdaSutra(
    number = "4.159", text = "भ्रस्जिगमिनमिहनिविश्यशां वृद्धिश्च", pratyaya = "ष्ट्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.SH, ItMarker.N),
    note = "धातु को वृद्धि होती है।",
    words = listOf(
        UnadiWord("06.0004", "भ्रस्ज्", "भ्राष्ट्र", "भाड़", setOf(Linga.PUMS), stem = "भ्राष्"),
        UnadiWord("01.1137", "गम्", "गान्त्र", "गाड़ी", setOf(Linga.NAPUMSAKA), stem = "गाम्"),
        UnadiWord("01.1136", "नम्", "नान्त्र", "स्तोत्र", setOf(Linga.NAPUMSAKA), stem = "नाम्"),
        UnadiWord("02.0002", "हन्", "हान्त्र", "मृत्यु", setOf(Linga.NAPUMSAKA), stem = "हान्"),
        UnadiWord("06.0160", "विश्", "वैष्ट्र", "लोक", setOf(Linga.NAPUMSAKA), stem = "वैश्"),
        UnadiWord("05.0020", "अश्", "आष्ट्र", "आकाश", setOf(Linga.NAPUMSAKA), stem = "आश्"),
    ),
)
