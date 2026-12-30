package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.118 लट् स्मे: नडेन स्म पुराधीयते. */
object LatSmeSutra : LakaraSutra(
    "3.2.118", "लट् स्मे",
    "स्म के योग में परोक्ष भूत में लट् होता है।",
    setOf(Lakara.LAT),
) {
    override fun applies(ask: LakaraAsk) = ask.kala == KriyaKala.BHUTA_PAROKSHA && ask.beside("स्म")
}
