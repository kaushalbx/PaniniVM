package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.11 धेट इच्च: धेन, धेना. */
object DhetaIccaSutra : UnadiShabdaSutra(
    number = "3.11", text = "धेट इच्च", pratyaya = "न", surface = "न",
    note = "धातु को इ होता है।",
    words = listOf(
        UnadiWord("01.1050", "धे", "धेन", "समुद्र", setOf(Linga.PUMS), stem = "धि"),
        UnadiWord("01.1050", "धे", "धेना", "नदी", setOf(Linga.STRI), stem = "धि"),
    ),
)
