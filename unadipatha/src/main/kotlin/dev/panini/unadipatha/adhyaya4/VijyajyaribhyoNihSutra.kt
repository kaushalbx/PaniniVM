package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.48 वीज्याज्यरिभ्यो निः: वेणि, ज्यानि, जूर्णि. */
object VijyajyaribhyoNihSutra : UnadiShabdaSutra(
    number = "4.48", text = "वीज्याज्यरिभ्यो निः", pratyaya = "नि", surface = "नि",
    note = "बहुल होने से णत्व होता है।",
    words = listOf(
        UnadiWord("02.0043", "वी", "वेणि", "चोटी", setOf(Linga.STRI), surface = "णि"),
        UnadiWord("09.0034", "ज्या", "ज्यानि", "हानि", setOf(Linga.STRI)),
        UnadiWord("01.0885", "ज्वर्", "जूर्णि", "ज्वर", setOf(Linga.STRI), stem = "जूर्"),
    ),
)
