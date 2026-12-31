package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.112 खलतिः: खलति. */
object KhalatihSutra : UnadiShabdaSutra(
    number = "3.112", text = "खलतिः", pratyaya = "अतच्", surface = "अति",
    note = "स् का लोप और प्रत्यय के अन्त को इ होता है।",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0625", "स्खल्", "खलति", "गंजा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "खल्"),
    ),
)
