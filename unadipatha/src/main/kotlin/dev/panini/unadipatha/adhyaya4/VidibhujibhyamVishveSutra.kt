package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.237 विदिभुजिभ्यां विश्वे: विश्ववेदस्, विश्वभोजस्. */
object VidibhujibhyamVishveSutra : UnadiShabdaSutra(
    number = "4.237", text = "विदिभुजिभ्यां विश्वे", pratyaya = "असि", surface = "अस्",
    note = "विश्व उपपद रहते।",
    words = listOf(
        UnadiWord("02.0059", "विद्", "विश्ववेदस्", "सर्वज्ञ", setOf(Linga.PUMS), before = "विश्व"),
        UnadiWord("07.0017", "भुज्", "विश्वभोजस्", "सब का भोक्ता", setOf(Linga.PUMS), before = "विश्व"),
    ),
)
