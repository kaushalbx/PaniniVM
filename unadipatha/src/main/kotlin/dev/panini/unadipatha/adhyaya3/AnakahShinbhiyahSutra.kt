package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.82 आनकः शीङ्भियः: शयानक, भयानक. */
object AnakahShinbhiyahSutra : UnadiShabdaSutra(
    number = "3.82", text = "आनकः शीङ्भियः", pratyaya = "आनक", surface = "आनक",
    words = listOf(
        UnadiWord("02.0026", "शी", "शयानक", "अजगर", setOf(Linga.PUMS)),
        UnadiWord("03.0002", "भी", "भयानक", "भयंकर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
