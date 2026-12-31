package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.179 वसेस्तिः: वस्ति, शास्ति, अगस्ति. */
object VasestihSutra : UnadiShabdaSutra(
    number = "4.179", text = "वसेस्तिः", pratyaya = "ति", surface = "ति",
    note = "अगस्ति में शकन्ध्वादि होने से पररूप होता है।",
    words = listOf(
        UnadiWord("02.0013", "वस्", "वस्ति", "मूत्राशय, वस्त्र का छोर", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("02.0012", "शास्", "शास्ति", "राजदण्ड", setOf(Linga.STRI)),
        UnadiWord("04.0106", "अस्", "अगस्ति", "अगस्त्य", setOf(Linga.PUMS), before = "अग्"),
    ),
)
