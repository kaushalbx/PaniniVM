package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.23 पानीविषिभ्यः पः: पाप, नेप, नीप, वेष्प. */
object PanivishibhyahPahSutra : UnadiShabdaSutra(
    number = "3.23", text = "पानीविषिभ्यः पः", pratyaya = "प", surface = "प",
    words = listOf(
        UnadiWord("02.0051", "पा", "पाप", "पाप", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.1049", "नी", "नेप", "पुरोहित", setOf(Linga.PUMS)),
        UnadiWord("01.1049", "नी", "नीप", "कदम्ब", setOf(Linga.PUMS), stem = "नी", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0794", "विष्", "वेष्प", "जल", setOf(Linga.PUMS)),
    ),
)
