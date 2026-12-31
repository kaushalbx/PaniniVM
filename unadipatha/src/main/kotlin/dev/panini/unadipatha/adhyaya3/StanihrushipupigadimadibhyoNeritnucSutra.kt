package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.29 स्तनिह्रुषिपुपिगदिमदिभ्यो णेरित्नुच्: स्तनयित्नु, हर्षयित्नु, पोषयित्नु, गदयित्नु. */
object StanihrushipupigadimadibhyoNeritnucSutra : UnadiShabdaSutra(
    number = "3.29", text = "स्तनिह्रुषिपुपिगदिमदिभ्यो णेरित्नुच्", pratyaya = "इत्नुच्", surface = "इत्नु",
    itMarkers = setOf(ItMarker.CIT),
    note = "णिच् को ६.४.५५ से अय् आदेश होता है।",
    words = listOf(
        UnadiWord("10.0398", "स्तन", "स्तनयित्नु", "मेघ", setOf(Linga.PUMS), stem = "स्तनय्"),
        UnadiWord("04.0142", "हृष्", "हर्षयित्नु", "हर्ष देने वाला", setOf(Linga.PUMS), stem = "हर्षय्"),
        UnadiWord("01.0797", "पुष्", "पोषयित्नु", "पोषक", setOf(Linga.PUMS), stem = "पोषय्"),
        UnadiWord("10.0399", "गद", "गदयित्नु", "बकवादी", setOf(Linga.PUMS), stem = "गदय्"),
        UnadiWord("04.0105", "मद्", "मदयित्नु", "मदिरा", setOf(Linga.PUMS), stem = "मदय्"),
    ),
)
