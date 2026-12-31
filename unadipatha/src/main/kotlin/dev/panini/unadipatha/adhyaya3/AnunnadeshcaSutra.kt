package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.52 अनुङ्नदेश्च: नदनु, क्षिपणु. */
object AnunnadeshcaSutra : UnadiShabdaSutra(
    number = "3.52", text = "अनुङ्नदेश्च", pratyaya = "अनुङ्", surface = "अनु",
    itMarkers = setOf(ItMarker.NGIT),
    words = listOf(
        UnadiWord("01.0056", "नद्", "नदनु", "मेघ", setOf(Linga.PUMS)),
        UnadiWord("06.0005", "क्षिप्", "क्षिपणु", "वायु", setOf(Linga.PUMS)),
    ),
)
