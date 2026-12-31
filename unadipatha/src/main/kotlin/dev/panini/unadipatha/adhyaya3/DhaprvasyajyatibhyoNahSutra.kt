package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.6 धापॄवस्यज्यतिभ्यो नः: धाना, पर्ण, वस्न, वेन. */
object DhaprvasyajyatibhyoNahSutra : UnadiShabdaSutra(
    number = "3.6", text = "धापॄवस्यज्यतिभ्यो नः", pratyaya = "न", surface = "न",
    words = listOf(
        UnadiWord("03.0011", "धा", "धाना", "भुना जौ", setOf(Linga.STRI)),
        UnadiWord("03.0004", "पॄ", "पर्ण", "पत्ता", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0004", "पॄ", "पर्ण", "पलाश", setOf(Linga.PUMS)),
        UnadiWord("01.1160", "वस्", "वस्न", "मूल्य, वेतन", setOf(Linga.PUMS)),
        UnadiWord("01.0262", "अज्", "वेन", "एक राजा", setOf(Linga.PUMS), stem = "वी"),
        UnadiWord("01.0038", "अत्", "अत्न", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("01.1092", "श्रु", "श्रोण", "लँगड़ा", setOf(Linga.PUMS)),
    ),
)
