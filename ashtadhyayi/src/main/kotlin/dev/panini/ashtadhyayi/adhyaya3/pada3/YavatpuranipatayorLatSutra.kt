package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.4 यावत्पुरानिपातयोर्लट्: यावद् भुङ्क्ते, पुरा भुङ्क्ते. */
object YavatpuranipatayorLatSutra : LakaraSutra(
    "3.3.4", "यावत्पुरानिपातयोर्लट्",
    "यावत्, पुरा निपात के योग में भविष्यत् में लट् होता है।",
    setOf(Lakara.LAT),
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.beside("यावत्", "पुरा")
}
