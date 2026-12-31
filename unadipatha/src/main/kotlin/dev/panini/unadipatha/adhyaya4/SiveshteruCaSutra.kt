package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.93 सिवेष्टेरू च: सूच, सूची. */
object SiveshteruCaSutra : UnadiShabdaSutra(
    number = "4.93", text = "सिवेष्टेरू च", pratyaya = "चट्", surface = "च",
    itMarkers = setOf(ItMarker.T),
    note = "टि को ऊ आदेश होता है।",
    words = listOf(
        UnadiWord("04.0002", "सिव्", "सूच", "कुश का अंकुर", setOf(Linga.PUMS), stem = "सू", barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("04.0002", "सिव्", "सूची", "सुई", setOf(Linga.STRI), stem = "सू", barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
