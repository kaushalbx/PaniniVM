package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.124 रुषेर्निलुष् च: लुषभ. */
object RushernilushCaSutra : UnadiShabdaSutra(
    number = "3.124", text = "रुषेर्निलुष् च", pratyaya = "अभच्", surface = "अभ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT, ItMarker.N),
    note = "रुष् को लुष् आदेश होता है।",
    words = listOf(
        UnadiWord("01.0789", "रुष्", "लुषभ", "मतवाला हाथी", setOf(Linga.PUMS), stem = "लुष्"),
    ),
)
