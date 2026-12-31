package dev.panini.unadipatha.adhyaya4

import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.36 विषा विहा: विषा, विहा. */
object VishaVihaSutra : UnadiShabdaSutra(
    number = "4.36", text = "विषा विहा", pratyaya = "आ", surface = "आ",
    note = "वि उपपद रहते; ये दोनों अव्यय हैं।",
    nipatita = true,
    words = listOf(
        UnadiWord("04.0042", "सो", "विषा", "बुद्धि", stem = "ष्", before = "वि"),
        UnadiWord("03.0009", "हा", "विहा", "स्वर्ग", stem = "ह्", before = "वि"),
    ),
)
