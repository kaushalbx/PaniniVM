package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.23 सर्तेर्नुम् च: सृणीका. */
object SarternumCaSutra : UnadiShabdaSutra(
    number = "4.23", text = "सर्तेर्नुम् च", pratyaya = "ईकन्", surface = "ईक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु को नुम् आगम होता है।",
    words = listOf(
        UnadiWord("01.1085", "सृ", "सृणीका", "लार", setOf(Linga.STRI), stem = "सृण्"),
    ),
)
