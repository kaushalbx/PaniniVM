package dev.panini.unadipatha.adhyaya2

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.102 अर्तिसृधृधम्यश्यवितॄभ्योऽनिः: सरणि, धरणि, धमनि, अमनि. */
object ArtisrdhrdhamyashyavitrbhyonihSutra : UnadiShabdaSutra(
    number = "2.102", text = "अर्तिसृधृधम्यश्यवितॄभ्योऽनिः", pratyaya = "अनि", surface = "अनि",
    words = listOf(
        UnadiWord("01.1085", "सृ", "सरणि", "मार्ग", setOf(Linga.STRI)),
        UnadiWord("01.1047", "धृ", "धरणि", "पृथ्वी", setOf(Linga.STRI)),
        UnadiWord("01.1076", "ध्मा", "धमनि", "नाड़ी", setOf(Linga.STRI), stem = "धम्"),
        UnadiWord("01.0536", "अम्", "अमनि", "गति", setOf(Linga.STRI)),
        UnadiWord("05.0020", "अश्", "अशनि", "वज्र", setOf(Linga.STRI)),
        UnadiWord("01.0684", "अव्", "अवनि", "पृथ्वी", setOf(Linga.STRI)),
        UnadiWord("01.1124", "तॄ", "तरणि", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("01.1154", "रञ्ज्", "रजनि", "रात", setOf(Linga.STRI), stem = "रज्"),
    ),
)
