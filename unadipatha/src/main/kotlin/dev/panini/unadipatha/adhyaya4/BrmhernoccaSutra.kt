package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.145 बृंहेर्नोच्च: ब्रह्मन्. */
object BrmhernoccaSutra : UnadiShabdaSutra(
    number = "4.145", text = "बृंहेर्नोच्च", pratyaya = "मनिन्", surface = "मन्",
    itMarkers = setOf(ItMarker.N),
    note = "धातु के न् को अ होता है।",
    words = listOf(
        UnadiWord("01.0837", "बृंह्", "ब्रह्मन्", "वेद, तत्त्व, तप", setOf(Linga.NAPUMSAKA), stem = "ब्रह्"),
        UnadiWord("01.0837", "बृंह्", "ब्रह्मन्", "ब्रह्मा, ब्राह्मण", setOf(Linga.PUMS), stem = "ब्रह्"),
    ),
)
