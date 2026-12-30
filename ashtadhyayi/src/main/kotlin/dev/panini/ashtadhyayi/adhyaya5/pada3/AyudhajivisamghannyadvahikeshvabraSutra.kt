package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.114 आयुधजीविसंघाञ्ञ्यड्वाहीकेष्वब्राह्मणराजन्यात्: कौण्डीबृस्य, क्षौद्रक्य, मालव्य. */
object AyudhajivisamghannyadvahikeshvabraSutra : TaddhitaAffixSutra(
    "5.3.114", "आयुधजीविसंघाञ्ञ्यड्वाहीकेष्वब्राह्मणराजन्यात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ञ्यट् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ञ्यट्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.AYUDHAJIVIN) && state.says(DerivationalEnvironment.VAHIKA_GRAMA)
}
