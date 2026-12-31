package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.80 पर्देर्नित्संप्रसारणमल्लोपश्च: पृदाकु. */
object PardernitsamprasaranamallopashcaSutra : UnadiShabdaSutra(
    number = "3.80", text = "पर्देर्नित्संप्रसारणमल्लोपश्च", pratyaya = "काकु", surface = "आकु",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु को संप्रसारण और अकार का लोप होता है।",
    words = listOf(
        UnadiWord("01.0029", "पर्द्", "पृदाकु", "बिच्छू, साँप, चीता", setOf(Linga.PUMS), stem = "पृद्"),
    ),
)
