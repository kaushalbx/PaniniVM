package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.40 कृदाधारार्चिकलिभ्यः कः: कर्क, दाक, धाक, राका. */
object KrdadhararcikalibhyahKahSutra : UnadiShabdaSutra(
    number = "3.40", text = "कृदाधारार्चिकलिभ्यः कः", pratyaya = "क", surface = "क",
    note = "बहुल होने से क् की इत्संज्ञा नहीं होती।",
    words = listOf(
        UnadiWord("08.0010", "कृ", "कर्क", "सफेद घोड़ा", setOf(Linga.PUMS)),
        UnadiWord("03.0010", "दा", "दाक", "दाता", setOf(Linga.PUMS)),
        UnadiWord("03.0011", "धा", "धाक", "बैल, आधार", setOf(Linga.PUMS)),
        UnadiWord("02.0052", "रा", "राका", "पूर्णिमा", setOf(Linga.STRI)),
        UnadiWord("01.0232", "अर्च्", "अर्क", "सूर्य", setOf(Linga.PUMS), stem = "अर्क्", surface = "अ"),
        UnadiWord("01.0570", "कल्", "कल्क", "पाप, दम्भ, तलछट", setOf(Linga.PUMS)),
    ),
)
