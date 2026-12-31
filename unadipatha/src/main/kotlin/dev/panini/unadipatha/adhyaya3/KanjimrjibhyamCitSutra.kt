package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.137 कञ्जिमृजिभ्यां चित्: कञ्जार, मार्जार. */
object KanjimrjibhyamCitSutra : UnadiShabdaSutra(
    number = "3.137", text = "कञ्जिमृजिभ्यां चित्", pratyaya = "आरन्", surface = "आर",
    itMarkers = setOf(ItMarker.CIT, ItMarker.N),
    note = "मृज् को वृद्धि ७.२.११४ से होती है।",
    words = listOf(
        UnadiWord(null, "कञ्ज्", "कञ्जार", "मोर", setOf(Linga.PUMS)),
        UnadiWord("02.0061", "मृज्", "मार्जार", "बिलाव", setOf(Linga.PUMS), stem = "मार्ज्"),
    ),
)
