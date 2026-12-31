package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.7 लक्षेरट् च: लक्षण, लक्ष्मण, लक्षणा, लक्ष्मणा. */
object LaksheratCaSutra : UnadiShabdaSutra(
    number = "3.7", text = "लक्षेरट् च", pratyaya = "न", surface = "न",
    note = "प्रत्यय से पहले अट् अथवा मुट् आगम होता है।",
    words = listOf(
        UnadiWord("10.0006", "लक्ष्", "लक्षण", "चिह्न, नाम", setOf(Linga.NAPUMSAKA), surface = "अन"),
        UnadiWord("10.0006", "लक्ष्", "लक्ष्मण", "चिह्न, नाम", setOf(Linga.NAPUMSAKA), surface = "मन"),
        UnadiWord("10.0006", "लक्ष्", "लक्षणा", "हंसी", setOf(Linga.STRI), surface = "अन"),
        UnadiWord("10.0006", "लक्ष्", "लक्ष्मणा", "सारसी", setOf(Linga.STRI), surface = "मन"),
    ),
)
