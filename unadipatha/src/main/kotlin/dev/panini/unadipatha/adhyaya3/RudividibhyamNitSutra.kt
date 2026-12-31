package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.115 रुदिविदिभ्यां ङित्: रुदथ, विदथ. */
object RudividibhyamNitSutra : UnadiShabdaSutra(
    number = "3.115", text = "रुदिविदिभ्यां ङित्", pratyaya = "अथ", surface = "अथ",
    itMarkers = setOf(ItMarker.NGIT),
    words = listOf(
        UnadiWord("02.0062", "रुद्", "रुदथ", "शिशु", setOf(Linga.PUMS)),
        UnadiWord("02.0059", "विद्", "विदथ", "ज्ञानी", setOf(Linga.PUMS)),
    ),
)
