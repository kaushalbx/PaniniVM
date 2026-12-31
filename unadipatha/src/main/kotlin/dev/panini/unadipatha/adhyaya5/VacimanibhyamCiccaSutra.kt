package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.39 वचिमनिभ्यां चिच्च: वठर, मठर. */
object VacimanibhyamCiccaSutra : UnadiShabdaSutra(
    number = "5.39", text = "वचिमनिभ्यां चिच्च", pratyaya = "अर", surface = "अर",
    itMarkers = setOf(ItMarker.CIT),
    note = "अन्त्य को ठ् होता है।",
    words = listOf(
        UnadiWord("02.0058", "वच्", "वठर", "मूर्ख", setOf(Linga.PUMS), stem = "वठ्"),
        UnadiWord("04.0073", "मन्", "मठर", "मुनि, मद्यप", setOf(Linga.PUMS), stem = "मठ्"),
    ),
)
