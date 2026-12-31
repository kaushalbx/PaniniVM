package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.84 उल्मुकदर्विहोमिनः: उल्मुक, दर्वि, होमिन्. */
object UlmukadarvihominahSutra : UnadiShabdaSutra(
    number = "3.84", text = "उल्मुकदर्विहोमिनः", pratyaya = "मुक्, अवि, मिन्", surface = "मुक",
    note = "तीन शब्द तीन प्रत्ययों से निपातित हैं।",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0792", "उष्", "उल्मुक", "जलता अंगारा", setOf(Linga.NAPUMSAKA), stem = "उल्", affix = UnadiRootPratyaya("मुक", "मुक"), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("09.0026", "दॄ", "दर्वि", "कलछी", setOf(Linga.STRI), affix = UnadiRootPratyaya("वि", "वि")),
        UnadiWord("03.0001", "हु", "होमिन्", "होम करने वाला", setOf(Linga.PUMS), affix = UnadiRootPratyaya("मिन्", "मिन्")),
    ),
)
