package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.149 इणस्तशन्तशसुनौ: एतश, एतशस्. */
object InastashantashasunauSutra : UnadiShabdaSutra(
    number = "3.149", text = "इणस्तशन्तशसुनौ", pratyaya = "तशन्, तशसुन्", surface = "तश",
    itMarkers = setOf(ItMarker.N),
    note = "तशन् और तशसुन् होते हैं।",
    words = listOf(
        UnadiWord("02.0040", "इ", "एतश", "ब्राह्मण", setOf(Linga.PUMS), affix = UnadiRootPratyaya("तशन्", "तश", setOf(ItMarker.N))),
        UnadiWord("02.0040", "इ", "एतशस्", "ब्राह्मण", setOf(Linga.PUMS), affix = UnadiRootPratyaya("तशसुन्", "तशस्", setOf(ItMarker.N))),
    ),
)
