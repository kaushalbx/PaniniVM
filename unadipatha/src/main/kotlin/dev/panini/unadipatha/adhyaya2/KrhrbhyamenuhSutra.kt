package dev.panini.unadipatha.adhyaya2

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.1 कृहृभ्यामेणुः: करेणु, हरेणु. */
object KrhrbhyamenuhSutra : UnadiShabdaSutra(
    number = "2.1", text = "कृहृभ्यामेणुः", pratyaya = "एणु", surface = "एणु",
    words = listOf(
        UnadiWord("08.0010", "कृ", "करेणु", "हाथी", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("01.1046", "हृ", "हरेणु", "एक गन्धद्रव्य", setOf(Linga.PUMS)),
    ),
)
