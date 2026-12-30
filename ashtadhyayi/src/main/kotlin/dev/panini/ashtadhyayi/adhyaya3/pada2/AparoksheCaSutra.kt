package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.119 अपरोक्षे च: एवं स्म पिता ब्रवीति. */
object AparoksheCaSutra : LakaraSutra(
    "3.2.119", "अपरोक्षे च",
    "स्म के योग में अपरोक्ष अनद्यतन भूत में भी लट् होता है।",
    setOf(Lakara.LAT),
) {
    override fun applies(ask: LakaraAsk) = ask.kala == KriyaKala.BHUTA_ANADYATANA && ask.beside("स्म")
}
