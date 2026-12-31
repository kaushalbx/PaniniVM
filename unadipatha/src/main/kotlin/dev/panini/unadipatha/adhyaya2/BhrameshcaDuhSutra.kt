package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.69 भ्रमेश्च डूः: भ्रू, अग्रेगू. */
object BhrameshcaDuhSutra : UnadiShabdaSutra(
    number = "2.69", text = "भ्रमेश्च डूः", pratyaya = "डू", surface = "ऊ",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.0985", "भ्रम्", "भ्रू", "भौंह", setOf(Linga.STRI), stem = "भ्र्"),
        UnadiWord("01.1137", "गम्", "अग्रेगू", "आगे चलने वाला", setOf(Linga.PUMS), stem = "ग्", before = "अग्रे"),
    ),
)
