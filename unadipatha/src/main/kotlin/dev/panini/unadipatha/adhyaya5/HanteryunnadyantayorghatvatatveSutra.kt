package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.42 हन्तेर्युन्नाद्यन्तयोर्घत्वतत्वे: घातन. */
object HanteryunnadyantayorghatvatatveSutra : UnadiShabdaSutra(
    number = "5.42", text = "हन्तेर्युन्नाद्यन्तयोर्घत्वतत्वे", pratyaya = "युन्", surface = "अन",
    itMarkers = setOf(ItMarker.N),
    note = "आदि को घ् और अन्त्य को त् होता है।",
    words = listOf(
        UnadiWord("02.0002", "हन्", "घातन", "मारने वाला", setOf(Linga.PUMS), stem = "घात्"),
    ),
)
