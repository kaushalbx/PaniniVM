package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.172 अशित्रादिभ्य इत्रोत्रौ: अशित्र, वहित्र, धरित्री, त्रोत्र. */
object AshitradibhyaItrotrauSutra : UnadiShabdaSutra(
    number = "4.172", text = "अशित्रादिभ्य इत्रोत्रौ", pratyaya = "इत्र, उत्र", surface = "इत्र",
    note = "अश् आदि से इत्र और त्रै आदि से उत्र होता है।",
    words = listOf(
        UnadiWord("09.0059", "अश्", "अशित्र", "चोरी, भोजन", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1159", "वह्", "वहित्र", "नाव", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1047", "धृ", "धरित्री", "पृथ्वी", setOf(Linga.STRI)),
        UnadiWord("01.1120", "त्रै", "त्रोत्र", "अंकुश", setOf(Linga.NAPUMSAKA), stem = "त्र्", affix = UnadiRootPratyaya("उत्र", "ओत्र")),
        UnadiWord("05.0008", "वृ", "वरुत्र", "ओढ़नी", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("उत्र", "उत्र")),
    ),
)
