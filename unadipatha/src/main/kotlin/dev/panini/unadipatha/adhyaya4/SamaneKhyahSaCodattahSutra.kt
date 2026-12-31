package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.136 समाने ख्यः स चोदात्तः: सखि. */
object SamaneKhyahSaCodattahSutra : UnadiShabdaSutra(
    number = "4.136", text = "समाने ख्यः स चोदात्तः", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT, ItMarker.DIT),
    note = "समान उपपद रहते; समान को स आदेश होता है और य् का लोप होता है।",
    words = listOf(
        UnadiWord("02.0055", "ख्या", "सखि", "मित्र", setOf(Linga.PUMS), stem = "ख्", before = "स", udatta = 0),
    ),
)
