package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.150 नामन् सीमन् व्योमन् रोमन् लोमन् पाप्मन् ध्यामन्: नामन्, सीमन्, व्योमन्, रोमन्. */
object NamanSimanVyomanRomanLomanPapmanDhyamanSutra : UnadiShabdaSutra(
    number = "4.150", text = "नामन् सीमन् व्योमन् रोमन् लोमन् पाप्मन् ध्यामन्", pratyaya = "मनिन्", surface = "मन्",
    itMarkers = setOf(ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("01.1078", "म्ना", "नामन्", "नाम", setOf(Linga.NAPUMSAKA), stem = "ना"),
        UnadiWord("05.0002", "सि", "सीमन्", "सीमा", setOf(Linga.STRI), stem = "सी", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.1162", "व्ये", "व्योमन्", "आकाश", setOf(Linga.NAPUMSAKA), stem = "व्यो"),
        UnadiWord("02.0028", "रु", "रोमन्", "रोआँ", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0028", "रु", "लोमन्", "रोआँ", setOf(Linga.NAPUMSAKA), stem = "लो"),
        UnadiWord("01.1074", "पा", "पाप्मन्", "पाप", setOf(Linga.PUMS), stem = "पाप्"),
        UnadiWord("01.1056", "ध्यै", "ध्यामन्", "परिमाण, तेज", setOf(Linga.NAPUMSAKA), stem = "ध्या"),
    ),
)
