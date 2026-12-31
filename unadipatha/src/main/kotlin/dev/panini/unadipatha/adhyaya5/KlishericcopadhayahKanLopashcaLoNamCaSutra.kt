package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.56 क्लिशेरीच्चोपधायाः कन् लोपश्च लो नाम् च: कीनाश. */
object KlishericcopadhayahKanLopashcaLoNamCaSutra : UnadiShabdaSutra(
    number = "5.56", text = "क्लिशेरीच्चोपधायाः कन् लोपश्च लो नाम् च", pratyaya = "कन्", surface = "अ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "उपधा को ई, ल् का लोप और नाम् आगम होता है।",
    words = listOf(
        UnadiWord("09.0058", "क्लिश्", "कीनाश", "यम", setOf(Linga.PUMS), stem = "कीनाश्"),
    ),
)
