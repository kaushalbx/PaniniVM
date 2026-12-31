package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.62 वॄतॄवदिहनिकमिकशिभ्यः सः: वर्स, तर्स, वत्स, हंस. */
object VrtrvadihanikamikashibhyahSahSutra : UnadiShabdaSutra(
    number = "3.62", text = "वॄतॄवदिहनिकमिकशिभ्यः सः", pratyaya = "स", surface = "स",
    words = listOf(
        UnadiWord("09.0019", "वॄ", "वर्स", "आच्छादन", setOf(Linga.PUMS), barred = setOf("8.3.59"), inferred = true),
        UnadiWord("01.1124", "तॄ", "तर्स", "बेड़ा, समुद्र", setOf(Linga.PUMS), barred = setOf("8.3.59"), inferred = true),
        UnadiWord("01.1164", "वद्", "वत्स", "बछड़ा", setOf(Linga.PUMS)),
        UnadiWord("01.1164", "वद्", "वत्स", "छाती", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0002", "हन्", "हंस", "हंस", setOf(Linga.PUMS)),
        UnadiWord("01.0511", "कम्", "कंस", "पानपात्र", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("01.0781", "कष्", "कक्ष", "काँख", setOf(Linga.NAPUMSAKA)),
    ),
)
