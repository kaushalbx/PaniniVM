package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.140 दीङो नुट् च: दीनार. */
object DinoNutCaSutra : UnadiShabdaSutra(
    number = "3.140", text = "दीङो नुट् च", pratyaya = "आरन्", surface = "आर",
    itMarkers = setOf(ItMarker.N),
    note = "प्रत्यय को नुट् आगम होता है।",
    words = listOf(
        UnadiWord("04.0029", "दी", "दीनार", "सोने का आभूषण", setOf(Linga.PUMS), surface = "नार", barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
