package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.96 सुञ्यसेर्ऋन्: स्वसृ. */
object SunyaserrnSutra : UnadiShabdaSutra(
    number = "2.96", text = "सुञ्यसेर्ऋन्", pratyaya = "ऋन्", surface = "ऋ",
    itMarkers = setOf(ItMarker.N),
    note = "सु उपपद रहते।",
    words = listOf(
        UnadiWord("04.0106", "अस्", "स्वसृ", "बहन", setOf(Linga.STRI), before = "सु"),
    ),
)
