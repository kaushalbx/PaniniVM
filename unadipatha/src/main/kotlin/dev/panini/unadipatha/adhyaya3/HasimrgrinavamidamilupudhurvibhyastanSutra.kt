package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.86 हसिमृग्रिणवाऽमिदमिलूपूधुर्विभ्यस्तन्: हस्त, मर्त, गर्त, एत. */
object HasimrgrinavamidamilupudhurvibhyastanSutra : UnadiShabdaSutra(
    number = "3.86", text = "हसिमृग्रिणवाऽमिदमिलूपूधुर्विभ्यस्तन्", pratyaya = "तन्", surface = "त",
    itMarkers = setOf(ItMarker.N),
    note = "इट् का निषेध ७.२.९ से होता है।",
    words = listOf(
        UnadiWord("01.0822", "हस्", "हस्त", "हाथ", setOf(Linga.PUMS)),
        UnadiWord("06.0139", "मृ", "मर्त", "मनुष्य", setOf(Linga.PUMS)),
        UnadiWord("06.0146", "गॄ", "गर्त", "गड्ढा", setOf(Linga.PUMS)),
        UnadiWord("02.0040", "इ", "एत", "चितकबरा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("02.0045", "वा", "वात", "वायु", setOf(Linga.PUMS)),
        UnadiWord("01.0536", "अम्", "अन्त", "अन्त", setOf(Linga.PUMS)),
        UnadiWord("04.0100", "दम्", "दन्त", "दाँत", setOf(Linga.PUMS)),
        UnadiWord("09.0016", "लू", "लोत", "आँसू का चिह्न", setOf(Linga.PUMS), stem = "लो"),
        UnadiWord("09.0014", "पू", "पोत", "बालक, नाव", setOf(Linga.PUMS), stem = "पो"),
        UnadiWord("01.0654", "धुर्व्", "धूर्त", "धूर्त", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "धूर्"),
        UnadiWord("01.0807", "तुस्", "तूस्त", "पाप, धूल, जटा", setOf(Linga.NAPUMSAKA), stem = "तूस्"),
    ),
)
