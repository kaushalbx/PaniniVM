package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.7 पातॄतुदिवचिरिचिसिचिभ्यस्थक्: पीथ, तीर्थ, तुत्थ, उक्थ. */
object PatrtudivaciricisicibhyasthakSutra : UnadiShabdaSutra(
    number = "2.7", text = "पातॄतुदिवचिरिचिसिचिभ्यस्थक्", pratyaya = "थक्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.1074", "पा", "पीथ", "सूर्य, घी", setOf(Linga.PUMS), stem = "पी"),
        UnadiWord("01.1124", "तॄ", "तीर्थ", "शास्त्र, घाट", setOf(Linga.NAPUMSAKA)),
        UnadiWord("06.0001", "तुद्", "तुत्थ", "अग्नि", setOf(Linga.PUMS)),
        UnadiWord("02.0058", "वच्", "उक्थ", "साम का भेद", setOf(Linga.NAPUMSAKA), stem = "उच्"),
        UnadiWord("07.0004", "रिच्", "रिक्थ", "धन", setOf(Linga.NAPUMSAKA)),
        UnadiWord("06.0022", "ऋच्", "ऋक्थ", "धन", setOf(Linga.NAPUMSAKA)),
        UnadiWord("06.0170", "सिच्", "सिक्थ", "मोम", setOf(Linga.NAPUMSAKA)),
    ),
)
