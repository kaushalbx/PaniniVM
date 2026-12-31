package dev.panini.unadipatha.adhyaya2

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.85 संश्चत्तृपद्वेहत्: संश्चत्, तृपत्, वेहत्. */
object SamshcattrpadvehatSutra : UnadiShabdaSutra(
    number = "2.85", text = "संश्चत्तृपद्वेहत्", pratyaya = "अति", surface = "अत्",
    note = "शतृ की तरह कार्य नहीं होते।",
    nipatita = true,
    words = listOf(
        UnadiWord("05.0005", "चि", "संश्चत्", "ठग", setOf(Linga.PUMS), stem = "श्च्", before = "सम्"),
        UnadiWord("04.0092", "तृप्", "तृपत्", "छाता", setOf(Linga.NAPUMSAKA), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("02.0002", "हन्", "वेहत्", "गर्भ गिराने वाली गाय", setOf(Linga.STRI), stem = "ह्", before = "वे"),
    ),
)
