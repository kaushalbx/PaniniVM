package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.20 यजिमनिशुन्धिदसिजनिभ्यो युच्: यज्यु, मन्यु, शुन्ध्यु, दस्यु. */
object YajimanishundhidasijanibhyoYucSutra : UnadiShabdaSutra(
    number = "3.20", text = "यजिमनिशुन्धिदसिजनिभ्यो युच्", pratyaya = "युच्", surface = "यु",
    itMarkers = setOf(ItMarker.CIT),
    note = "यहाँ यु को अन आदेश नहीं होता।",
    words = listOf(
        UnadiWord("01.1157", "यज्", "यज्यु", "अध्वर्यु", setOf(Linga.PUMS), barred = setOf("7.1.1"), inferred = true),
        UnadiWord("04.0073", "मन्", "मन्यु", "क्रोध, यज्ञ, दैन्य", setOf(Linga.PUMS), barred = setOf("7.1.1"), inferred = true),
        UnadiWord("01.0077", "शुन्ध्", "शुन्ध्यु", "अग्नि", setOf(Linga.PUMS), barred = setOf("7.1.1"), inferred = true),
        UnadiWord("04.0110", "दस्", "दस्यु", "चोर", setOf(Linga.PUMS), barred = setOf("7.1.1"), inferred = true),
        UnadiWord("04.0044", "जन्", "जन्यु", "शरीरधारी", setOf(Linga.PUMS), barred = setOf("7.1.1"), inferred = true),
    ),
)
