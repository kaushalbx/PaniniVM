package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.20 डित् खनेर्मुट् स चोदात्तः: मुख. */
object DitKhanermutSaCodattahSutra : UnadiShabdaSutra(
    number = "5.20", text = "डित् खनेर्मुट् स चोदात्तः", pratyaya = "अल्, अच्", surface = "अ",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप और धातु को मुट् आगम होता है।",
    words = listOf(
        UnadiWord("01.1020", "खन्", "मुख", "मुँह", setOf(Linga.NAPUMSAKA), stem = "मुख्", udatta = 0, barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
