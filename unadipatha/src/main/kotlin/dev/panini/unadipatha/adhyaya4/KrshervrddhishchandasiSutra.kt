package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.126 कृषेर्वृद्धिश्छन्दसि: कार्षि. */
object KrshervrddhishchandasiSutra : UnadiShabdaSutra(
    number = "4.126", text = "कृषेर्वृद्धिश्छन्दसि", pratyaya = "इञ्", surface = "इ",
    itMarkers = setOf(ItMarker.NYIT),
    note = "वेद में धातु को वृद्धि होती है।",
    words = listOf(
        UnadiWord("01.1145", "कृष्", "कार्षि", "जोतने वाला", setOf(Linga.PUMS), stem = "कार्ष्"),
    ),
)
