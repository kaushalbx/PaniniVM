package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.24 मृडः कीकच्कङ्कणौ: मृडीक, मृडङ्कण. */
object MrdahKikackankanauSutra : UnadiShabdaSutra(
    number = "4.24", text = "मृडः कीकच्कङ्कणौ", pratyaya = "कीकच्, कङ्कण", surface = "ईक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    note = "कीकच् और कङ्कण होते हैं।",
    words = listOf(
        UnadiWord("06.0053", "मृड्", "मृडीक", "मृग", setOf(Linga.PUMS)),
        UnadiWord("06.0053", "मृड्", "मृडङ्कण", "शिशु", setOf(Linga.PUMS), affix = UnadiRootPratyaya("कङ्कण", "अङ्कण", setOf(ItMarker.KIT))),
    ),
)
