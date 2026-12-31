package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.141 सर्तेरपः षुक् च: सर्षप. */
object SarterapahShukCaSutra : UnadiShabdaSutra(
    number = "3.141", text = "सर्तेरपः षुक् च", pratyaya = "अप", surface = "अप",
    note = "प्रत्यय से पहले षुक् आगम होता है।",
    words = listOf(
        UnadiWord("01.1085", "सृ", "सर्षप", "सरसों", setOf(Linga.PUMS), stem = "सर्ष्"),
    ),
)
