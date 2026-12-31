package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.193 श्रयतेः स्वाङ्गे शिरः किच्च: शिरस्. */
object ShrayatehSvangeShirahKiccaSutra : UnadiShabdaSutra(
    number = "4.193", text = "श्रयतेः स्वाङ्गे शिरः किच्च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "श्रि को शिर् आदेश होता है, अंग अर्थ में।",
    words = listOf(
        UnadiWord("01.1044", "श्रि", "शिरस्", "सिर", setOf(Linga.NAPUMSAKA), stem = "शिर्"),
    ),
)
