package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.28 अर्जेर्ऋज च: ऋजीष. */
object ArjerrjaCaSutra : UnadiShabdaSutra(
    number = "4.28", text = "अर्जेर्ऋज च", pratyaya = "ईषन्", surface = "ईष",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "अर्ज् को ऋज् आदेश होता है।",
    words = listOf(
        UnadiWord("01.0256", "अर्ज्", "ऋजीष", "तवा", setOf(Linga.NAPUMSAKA), stem = "ऋज्"),
    ),
)
