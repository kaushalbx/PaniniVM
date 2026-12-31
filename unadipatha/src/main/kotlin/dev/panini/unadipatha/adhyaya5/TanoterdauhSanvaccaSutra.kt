package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.52 तनोतेर्डउः सन्वच्च: तितउ. */
object TanoterdauhSanvaccaSutra : UnadiShabdaSutra(
    number = "5.52", text = "तनोतेर्डउः सन्वच्च", pratyaya = "डउ", surface = "अउ",
    itMarkers = setOf(ItMarker.DIT),
    note = "सन् की तरह द्वित्व होता है; डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("08.0001", "तन्", "तितउ", "छलनी", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "तित्", barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
