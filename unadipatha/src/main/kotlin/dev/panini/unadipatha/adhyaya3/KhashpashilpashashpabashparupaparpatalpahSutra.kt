package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.28 खष्पशिल्पशष्पबाष्परूपपर्पतल्पाः: खष्प, शिल्प, शष्प, बाष्प. */
object KhashpashilpashashpabashparupaparpatalpahSutra : UnadiShabdaSutra(
    number = "3.28", text = "खष्पशिल्पशष्पबाष्परूपपर्पतल्पाः", pratyaya = "प", surface = "प",
    nipatita = true,
    words = listOf(
        UnadiWord("01.1020", "खन्", "खष्प", "क्रोध, बलात्कार", setOf(Linga.PUMS), stem = "खष्"),
        UnadiWord("10.0419", "शील", "शिल्प", "कौशल", setOf(Linga.NAPUMSAKA), stem = "शिल्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0828", "शस्", "शष्प", "नई घास", setOf(Linga.NAPUMSAKA), stem = "शष्"),
        UnadiWord("01.0005", "बाध्", "बाष्प", "आँसू, भाप", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "बाष्"),
        UnadiWord("02.0028", "रु", "रूप", "रूप", setOf(Linga.NAPUMSAKA), stem = "रू", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("03.0004", "पॄ", "पर्प", "घर, नई घास", setOf(Linga.NAPUMSAKA)),
        UnadiWord("10.0087", "तल्", "तल्प", "शय्या", setOf(Linga.NAPUMSAKA)),
    ),
)
