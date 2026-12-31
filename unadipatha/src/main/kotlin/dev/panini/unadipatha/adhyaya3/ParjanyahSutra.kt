package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.103 पर्जन्यः: पर्जन्य. */
object ParjanyahSutra : UnadiShabdaSutra(
    number = "3.103", text = "पर्जन्यः", pratyaya = "अन्य", surface = "अन्य",
    note = "ष् को ज् होता है।",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0802", "पृष्", "पर्जन्य", "इन्द्र, मेघ", setOf(Linga.PUMS), stem = "पृज्"),
    ),
)
