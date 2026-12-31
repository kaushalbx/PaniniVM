package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.68 गमेर्डोः: गो, द्यो. */
object GamerdohSutra : UnadiShabdaSutra(
    number = "2.68", text = "गमेर्डोः", pratyaya = "डो", surface = "ओ",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.1137", "गम्", "गो", "बैल, गाय, भूमि", setOf(Linga.PUMS, Linga.STRI), stem = "ग्"),
        UnadiWord("01.0842", "द्युत्", "द्यो", "स्वर्ग, आकाश", setOf(Linga.STRI), stem = "द्य्"),
    ),
)
