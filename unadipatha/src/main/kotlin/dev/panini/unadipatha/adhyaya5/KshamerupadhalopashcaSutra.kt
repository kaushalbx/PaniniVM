package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.65 क्षमेरुपधालोपश्च: क्ष्मा. */
object KshamerupadhalopashcaSutra : UnadiShabdaSutra(
    number = "5.65", text = "क्षमेरुपधालोपश्च", pratyaya = "अच्", surface = "अ",
    itMarkers = setOf(ItMarker.CIT),
    note = "उपधा का लोप होता है।",
    words = listOf(
        UnadiWord("01.0510", "क्षम्", "क्ष्मा", "पृथ्वी", setOf(Linga.STRI), stem = "क्ष्म्"),
    ),
)
