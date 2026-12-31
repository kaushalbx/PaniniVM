package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.116 उपसर्गे वसेः: आवसथ, संवसथ. */
object UpasargeVasehSutra : UnadiShabdaSutra(
    number = "3.116", text = "उपसर्गे वसेः", pratyaya = "अथ", surface = "अथ",
    note = "उपसर्ग उपपद रहते।",
    words = listOf(
        UnadiWord("01.1160", "वस्", "आवसथ", "घर", setOf(Linga.PUMS), before = "आ"),
        UnadiWord("01.1160", "वस्", "संवसथ", "ग्राम", setOf(Linga.PUMS), before = "सम्"),
    ),
)
