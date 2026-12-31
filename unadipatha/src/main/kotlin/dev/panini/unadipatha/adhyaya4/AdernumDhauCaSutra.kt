package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.205 अदेर्नुम् धौ च: अन्धस्. */
object AdernumDhauCaSutra : UnadiShabdaSutra(
    number = "4.205", text = "अदेर्नुम् धौ च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "अन्न अर्थ में नुम् आगम और द् को ध् होता है।",
    words = listOf(
        UnadiWord("02.0001", "अद्", "अन्धस्", "अन्न", setOf(Linga.NAPUMSAKA), stem = "अन्ध्"),
    ),
)
