package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.83 आणको लुधुशिघिधाञ्भ्यः: लवाणक, धवानक, शिङ्घाणक, धाणक. */
object AnakoLudhushighidhanbhyahSutra : UnadiShabdaSutra(
    number = "3.83", text = "आणको लुधुशिघिधाञ्भ्यः", pratyaya = "आणक", surface = "आणक",
    words = listOf(
        UnadiWord("09.0016", "लू", "लवाणक", "दराँती", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0010", "धू", "धवानक", "वायु", setOf(Linga.PUMS), surface = "आनक"),
        UnadiWord("01.0184", "शिङ्घ्", "शिङ्घाणक", "कफ", setOf(Linga.PUMS)),
        UnadiWord("03.0011", "धा", "धाणक", "दीनार का भाग", setOf(Linga.PUMS)),
    ),
)
