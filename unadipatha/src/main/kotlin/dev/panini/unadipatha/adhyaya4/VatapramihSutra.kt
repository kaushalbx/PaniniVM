package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.1 वातप्रमीः: वातप्रमी. */
object VatapramihSutra : UnadiShabdaSutra(
    number = "4.1", text = "वातप्रमीः", pratyaya = "ई", surface = "ई",
    itMarkers = setOf(ItMarker.KIT),
    note = "वात उपपद रहते।",
    nipatita = true,
    words = listOf(
        UnadiWord("02.0057", "मा", "वातप्रमी", "एक मृग", setOf(Linga.PUMS), stem = "प्रम्", before = "वात"),
    ),
)
