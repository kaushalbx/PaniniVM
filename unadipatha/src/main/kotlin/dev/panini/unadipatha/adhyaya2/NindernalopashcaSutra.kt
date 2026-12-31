package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.17 निन्देर्नलोपश्च: निद्रा. */
object NindernalopashcaSutra : UnadiShabdaSutra(
    number = "2.17", text = "निन्देर्नलोपश्च", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के न् का लोप होता है।",
    words = listOf(
        UnadiWord("01.0069", "निन्द्", "निद्रा", "नींद", setOf(Linga.STRI), stem = "निद्"),
    ),
)
