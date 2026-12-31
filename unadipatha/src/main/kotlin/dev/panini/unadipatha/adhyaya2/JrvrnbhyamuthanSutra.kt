package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.6 जॄवृञ्भ्यामूथन्: जरूथ, वरूथ. */
object JrvrnbhyamuthanSutra : UnadiShabdaSutra(
    number = "2.6", text = "जॄवृञ्भ्यामूथन्", pratyaya = "ऊथन्", surface = "ऊथ",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("04.0025", "जॄ", "जरूथ", "मांस", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0008", "वृ", "वरूथ", "रथ का रक्षक आवरण", setOf(Linga.PUMS)),
    ),
)
