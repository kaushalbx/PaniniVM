package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.91 कुवश्चट् दीर्घश्च: कूची. */
object KuvashcatDirghashcaSutra : UnadiShabdaSutra(
    number = "4.91", text = "कुवश्चट् दीर्घश्च", pratyaya = "चट्", surface = "च",
    itMarkers = setOf(ItMarker.T),
    note = "धातु के उकार को दीर्घ होता है।",
    words = listOf(
        UnadiWord("02.0037", "कु", "कूची", "कूची", setOf(Linga.STRI), stem = "कू", barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
