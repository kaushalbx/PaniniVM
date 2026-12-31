package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.22 सर्तेरयुः: सरयु, सरयू. */
object SarterayuhSutra : UnadiShabdaSutra(
    number = "3.22", text = "सर्तेरयुः", pratyaya = "अयु", surface = "अयु",
    note = "अयू भी पाठ है।",
    words = listOf(
        UnadiWord("01.1085", "सृ", "सरयु", "एक नदी", setOf(Linga.STRI)),
        UnadiWord("01.1085", "सृ", "सरयू", "एक नदी", setOf(Linga.STRI), surface = "अयू"),
    ),
)
