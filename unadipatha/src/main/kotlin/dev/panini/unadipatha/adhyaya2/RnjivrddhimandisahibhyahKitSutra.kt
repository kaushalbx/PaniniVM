package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.87 ऋञ्जिवृद्धिमन्दिसहिभ्यः कित्: ऋञ्जसान, वृधसान, मन्दसान, सहसान. */
object RnjivrddhimandisahibhyahKitSutra : UnadiShabdaSutra(
    number = "2.87", text = "ऋञ्जिवृद्धिमन्दिसहिभ्यः कित्", pratyaya = "असानच्", surface = "असान",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("01.0201", "ऋञ्ज्", "ऋञ्जसान", "मेघ", setOf(Linga.PUMS)),
        UnadiWord("01.0863", "वृध्", "वृधसान", "पुरुष", setOf(Linga.PUMS)),
        UnadiWord("01.0013", "मन्द्", "मन्दसान", "अग्नि, जीव", setOf(Linga.PUMS)),
        UnadiWord("01.0988", "सह्", "सहसान", "यज्ञ, मोर", setOf(Linga.PUMS)),
    ),
)
