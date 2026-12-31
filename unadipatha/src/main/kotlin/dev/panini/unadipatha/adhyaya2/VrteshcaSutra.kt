package dev.panini.unadipatha.adhyaya2

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.106 वृतेश्च: वर्तनि, वर्त्मनि. */
object VrteshcaSutra : UnadiShabdaSutra(
    number = "2.106", text = "वृतेश्च", pratyaya = "अनि", surface = "अनि",
    note = "गोवर्धन के मत में मुट् भी होता है।",
    words = listOf(
        UnadiWord("01.0862", "वृत्", "वर्तनि", "मार्ग", setOf(Linga.STRI)),
        UnadiWord("01.0862", "वृत्", "वर्त्मनि", "मार्ग", setOf(Linga.STRI), surface = "मनि"),
    ),
)
