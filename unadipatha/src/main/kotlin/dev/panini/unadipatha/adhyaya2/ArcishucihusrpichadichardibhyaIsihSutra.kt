package dev.panini.unadipatha.adhyaya2

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.108 अर्चिशुचिहुसृपिछादिछर्दिभ्य इसिः: अर्चिस्, शोचिस्, हविस्, सर्पिस्. */
object ArcishucihusrpichadichardibhyaIsihSutra : UnadiShabdaSutra(
    number = "2.108", text = "अर्चिशुचिहुसृपिछादिछर्दिभ्य इसिः", pratyaya = "इसि", surface = "इस्",
    note = "णिच् का लोप और छद् को ह्रस्व ६.४.९७ से होता है।",
    words = listOf(
        UnadiWord("01.0232", "अर्च्", "अर्चिस्", "ज्वाला", setOf(Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0210", "शुच्", "शोचिस्", "दीप्ति", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0001", "हु", "हविस्", "आहुति", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1138", "सृप्", "सर्पिस्", "घी", setOf(Linga.NAPUMSAKA)),
        UnadiWord("10.0370", "छद्", "छदिस्", "छत", setOf(Linga.NAPUMSAKA)),
        UnadiWord("10.0078", "छर्द्", "छर्दिस्", "वमन", setOf(Linga.NAPUMSAKA)),
    ),
)
