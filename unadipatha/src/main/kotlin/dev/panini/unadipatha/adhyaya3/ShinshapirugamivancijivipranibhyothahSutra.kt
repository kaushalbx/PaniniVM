package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.113 शीङ्शपिरुगमिवञ्चिजीविप्राणिभ्योऽथः: शयथ, शपथ, रवथ, गमथ. */
object ShinshapirugamivancijivipranibhyothahSutra : UnadiShabdaSutra(
    number = "3.113", text = "शीङ्शपिरुगमिवञ्चिजीविप्राणिभ्योऽथः", pratyaya = "अथ", surface = "अथ",
    words = listOf(
        UnadiWord("02.0026", "शी", "शयथ", "अजगर", setOf(Linga.PUMS)),
        UnadiWord("01.1155", "शप्", "शपथ", "सौगन्ध", setOf(Linga.PUMS)),
        UnadiWord("02.0028", "रु", "रवथ", "कोयल", setOf(Linga.PUMS)),
        UnadiWord("01.1137", "गम्", "गमथ", "पथिक, मार्ग", setOf(Linga.PUMS)),
        UnadiWord("01.0216", "वञ्च्", "वञ्चथ", "धूर्त", setOf(Linga.PUMS)),
        UnadiWord("01.0011", "वन्द्", "वन्दथ", "स्तोता", setOf(Linga.PUMS)),
        UnadiWord("01.0643", "जीव्", "जीवथ", "दीर्घायु", setOf(Linga.PUMS)),
        UnadiWord("02.0065", "अन्", "प्राणथ", "बलवान्", setOf(Linga.PUMS), before = "प्र"),
        UnadiWord("04.0098", "शम्", "शमथ", "शान्ति", setOf(Linga.PUMS)),
        UnadiWord("04.0100", "दम्", "दमथ", "दमन", setOf(Linga.PUMS)),
    ),
)
