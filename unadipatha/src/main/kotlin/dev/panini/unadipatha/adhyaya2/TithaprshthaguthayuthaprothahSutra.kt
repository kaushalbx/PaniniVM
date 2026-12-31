package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.12 तिथपृष्ठगूथयूथप्रोथाः: तिथ, पृष्ठ, गूथ, यूथ. */
object TithaprshthaguthayuthaprothahSutra : UnadiShabdaSutra(
    number = "2.12", text = "तिथपृष्ठगूथयूथप्रोथाः", pratyaya = "थक्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT),
    nipatita = true,
    words = listOf(
        UnadiWord("01.1126", "तिज्", "तिथ", "अग्नि, काम", setOf(Linga.PUMS), stem = "ति"),
        UnadiWord("01.0802", "पृष्", "पृष्ठ", "पीठ", setOf(Linga.NAPUMSAKA)),
        UnadiWord("06.0134", "गु", "गूथ", "विष्ठा", setOf(Linga.NAPUMSAKA), stem = "गू"),
        UnadiWord("02.0027", "यु", "यूथ", "समूह", setOf(Linga.NAPUMSAKA), stem = "यू"),
        UnadiWord("01.1111", "प्रु", "प्रोथ", "घोड़े का नथुना", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "प्रो"),
    ),
)
