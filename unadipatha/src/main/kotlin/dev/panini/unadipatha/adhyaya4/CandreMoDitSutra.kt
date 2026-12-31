package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.227 चन्द्रे मो डित्: चन्द्रमस्. */
object CandreMoDitSutra : UnadiShabdaSutra(
    number = "4.227", text = "चन्द्रे मो डित्", pratyaya = "असि", surface = "अस्",
    itMarkers = setOf(ItMarker.DIT),
    note = "चन्द्र उपपद रहते; डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("03.0007", "मा", "चन्द्रमस्", "चन्द्रमा", setOf(Linga.PUMS), stem = "म्", before = "चन्द्र", udatta = 1),
    ),
)
