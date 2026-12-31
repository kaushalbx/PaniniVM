package dev.panini.unadipatha.adhyaya2

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.84 वर्तमाने पृषद्बृहन्महज्जगच्छतृवच्च: पृषत्, बृहत्, महत्, जगत्. */
object VartamanePrshadbrhanmahajjagacchatrvaccaSutra : UnadiShabdaSutra(
    number = "2.84", text = "वर्तमाने पृषद्बृहन्महज्जगच्छतृवच्च", pratyaya = "अति", surface = "अत्",
    note = "वर्तमान काल में; शतृ की तरह कार्य होते हैं और गुण नहीं होता।",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0802", "पृष्", "पृषत्", "बूँद", setOf(Linga.NAPUMSAKA), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0836", "बृह्", "बृहत्", "बड़ा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0831", "मह्", "महत्", "बड़ा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.1137", "गम्", "जगत्", "संसार", setOf(Linga.NAPUMSAKA), stem = "जग्"),
    ),
)
